package com.xxx.loan.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxx.loan.entity.Files;
import com.xxx.loan.mapper.FilesMapper;
import com.xxx.loan.service.FilesService;
import org.springframework.stereotype.Service;

@Service
public class FilesServiceImpl extends ServiceImpl<FilesMapper, Files> implements FilesService {
}
