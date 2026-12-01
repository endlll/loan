package com.xxx.loan.controller;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xxx.loan.common.Constants;
import com.xxx.loan.common.Result;
import com.xxx.loan.controller.dto.fileDataDTO;
import com.xxx.loan.entity.Files;
import com.xxx.loan.service.FilesService;
import com.xxx.loan.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.List;

/**
 * 文件上传相关接口
 * @Param file 前端传过来的文件
 * @return
 * @throws IOException
 */
@RestController
@RequestMapping("/file")
public class FileController {
    @Autowired
    private FilesService filesService;

//    上传文件目录地址
    @Value("${files.upload.path}")
    private String fileUploadPath;

    /**
     * 附件文件上传接口
     * @param file
     * @param uId
     * @return
     * @throws IOException
     */
    @PostMapping("/upload")
    public String upload(@RequestParam MultipartFile file,@RequestParam Integer uId) throws IOException {
        String originalFilename = file.getOriginalFilename();
        String type = FileUtil.extName(originalFilename);
        long size = file.getSize();
        //先存到磁盘
        File uploadParentFile = new File(fileUploadPath);
        //判断配置的文件目录是否存在，若不存在则创建一个新的文件目录
        if(!uploadParentFile.exists()){
            uploadParentFile.mkdir();
        }

        //定义一个文件唯一的标识码
//        String uuid = IdUtil.fastSimpleUUID();
//        String fileUUID = uuid+ StrUtil.DOT+type;
//        File uploadFile = new File(fileUploadPath + fileUUID);
        File uploadFile = new File(fileUploadPath + originalFilename);

        String md5;
        String url;

        //把获取到的文件存储到磁盘目录
        file.transferTo(uploadFile);

        //获取文件的md5,避免重复上传相同的文件
        md5 = SecureUtil.md5(uploadFile);
        //从数据库查询是否存在相同的记录
        Files dbFiles = getFileByMd5(md5);

        //获取文件的url
//        if( dbFiles != null){
//            url = dbFiles.getUrl();
            //由于文件已经存在，所以删除刚才上传的重复文件
//            uploadFile.delete();
//        }else{
//            url = "http://localhost:9090/file/" + fileUUID;
            url = "http://localhost:9090/file/" + originalFilename;
//        }

        //存储数据库
        Files saveFile = new Files();
        saveFile.setName(originalFilename);
        saveFile.setUid(uId);
        saveFile.setType(type);
        saveFile.setSize(size/1024);//将大小单位从b转为kb
        saveFile.setUrl(url);
        saveFile.setMd5(md5);
        saveFile.setUuid(originalFilename);
        //若同一用户重复上传，则覆盖之前的文件
        QueryWrapper<Files> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("uid",uId);
        Files one = filesService.getOne(queryWrapper);
        if(one != null){
            saveFile.setId(one.getId());
            filesService.updateById(saveFile);
        }else{
            filesService.save(saveFile);
        }
        return  "http://localhost:9090/file/"+uId;
    }

    /**
     * 头像上传接口
     * @param file
     * @param uId
     * @return
     * @throws IOException
     */
    @PostMapping("/upload/avatar")
    public String uploadAvatar(@RequestParam MultipartFile file,@RequestParam Integer uId) throws IOException {
        String originalFilename = file.getOriginalFilename();
        String type = FileUtil.extName(originalFilename);
        long size = file.getSize();
        //先存到磁盘
        File uploadParentFile = new File(fileUploadPath);
        //判断配置的文件目录是否存在，若不存在则创建一个新的文件目录
        if(!uploadParentFile.exists()){
            uploadParentFile.mkdir();
        }

        //定义一个文件唯一的标识码
        String uuid = IdUtil.fastSimpleUUID();
        String fileUUID = uuid+ StrUtil.DOT+type;
        File uploadFile = new File(fileUploadPath + fileUUID);
//        File uploadFile = new File(fileUploadPath + originalFilename);

        String md5;
        String url;

        //把获取到的文件存储到磁盘目录
        file.transferTo(uploadFile);

        //获取文件的md5,避免重复上传相同的文件
        md5 = SecureUtil.md5(uploadFile);
        //从数据库查询是否存在相同的记录
        Files dbFiles = getFileByMd5(md5);

        //获取文件的url
        if( dbFiles != null){
            url = dbFiles.getUrl();
            //由于文件已经存在，所以删除刚才上传的重复文件
            uploadFile.delete();
        }else{
            url = "http://localhost:9090/file/avatar/" + fileUUID;
//            url = "http://localhost:9090/file/" + originalFilename;
        }

        //存储数据库
        Files saveFile = new Files();
        saveFile.setName(originalFilename);
        saveFile.setUid(uId);
        saveFile.setType(type);
        saveFile.setSize(size/1024);//将大小单位从b转为kb
        saveFile.setUrl(url);
        saveFile.setMd5(md5);
        saveFile.setUuid(originalFilename);
        //若同一用户重复上传，则覆盖之前的文件
        QueryWrapper<Files> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("uid",uId);
        Files one = filesService.getOne(queryWrapper);
        if(one != null){
            saveFile.setId(one.getId());
            filesService.updateById(saveFile);
        }else{
            filesService.save(saveFile);
        }
        return  url;
    }

    /**
     * 文件下载接口  http://localhost:9090/file/download/{fileUUID}
//     * @param fileUUID
     * @param response
     * @throws IOException
     */
    @GetMapping("/{uId}")
    public Result download(@PathVariable Integer uId , HttpServletResponse response) throws IOException {
        QueryWrapper<Files> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("uid",uId);
        Files one = filesService.getOne(queryWrapper);
        if(one == null)
            return Result.error(Constants.CODE_500,"未查询到数据");
        else{
            //根据文件的唯一标识码获取文件
            File uploadFile = new File(fileUploadPath + one.getUuid());
            //设置输出流格式
            ServletOutputStream outputStream = response.getOutputStream();
            response.setHeader("Content-Disposition","attachment;filename="+ URLEncoder.encode(one.getUuid(),"UTF-8"));
            response.setContentType("application/octet-stream");

            //读取文件字节流
            outputStream.write(FileUtil.readBytes(uploadFile));
            outputStream.flush();
            outputStream.close();
            return Result.success();
        }
    }

    /**
     * 头像下载接口
     * @param uuid
     * @param response
     * @return
     * @throws IOException
     */
    @GetMapping("/avatar/{uuid}")
    public Result downloadAvatar(@PathVariable String uuid , HttpServletResponse response) throws IOException {
//        QueryWrapper<Files> queryWrapper = new QueryWrapper<>();
//        queryWrapper.eq("uid",uId);
//        Files one = filesService.getOne(queryWrapper);
//        if(one == null)
//            return Result.error(Constants.CODE_500,"未查询到数据");
//        else{
            //根据文件的唯一标识码获取文件
//            File uploadFile = new File(fileUploadPath + one.getUuid());
            File uploadFile = new File(fileUploadPath + uuid);
            //设置输出流格式
            ServletOutputStream outputStream = response.getOutputStream();
            response.setHeader("Content-Disposition","attachment;filename="+ URLEncoder.encode(uuid,"UTF-8"));
            response.setContentType("application/octet-stream");

            //读取文件字节流
            outputStream.write(FileUtil.readBytes(uploadFile));
            outputStream.flush();
            outputStream.close();
            return Result.success();
//        }
    }

    /**
     * 通过用户id查询文件
     * @param uId
     * @return
     */
    @GetMapping("/getByUid/{uId}")
    public Result getByUid(@PathVariable Integer uId){
        QueryWrapper<Files> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("uid",uId);
        return Result.success(filesService.getOne(queryWrapper));
    }

    /**
     * 通过文件的md5查询文件
     * @param md5
     * @return
     */
    private Files getFileByMd5(String md5){
        QueryWrapper<Files> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("md5",md5);
        List<Files> filesList = filesService.list(queryWrapper);
        return filesList.size() == 0 ? null : filesList.get(0);
    }
}
