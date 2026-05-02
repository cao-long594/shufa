package com.calligraphy.controller;

import com.calligraphy.common.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

@RestController
@RequestMapping("/api/file")
public class FileController {

    @Value("${file.upload-path}")
    private String uploadPath;

    /**
     * 通用文件上传接口
     * @param file 上传的文件
     * @param type 文件类型：avatar(头像), work(作品), banner(轮播图), calligrapher(书法家)
     */
    @PostMapping("/upload")
    public Result<?> upload(@RequestParam("file") MultipartFile file,
                            @RequestParam(value = "type", defaultValue = "common") String type) {
        if (file.isEmpty()) {
            return Result.error("请选择要上传的文件");
        }

        // 获取原始文件名
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null) {
            return Result.error("文件名不能为空");
        }

        // 检查文件类型
        String suffix = originalFilename.substring(originalFilename.lastIndexOf(".")).toLowerCase();
        if (!isAllowedImageType(suffix)) {
            return Result.error("只支持 jpg、jpeg、png、gif 格式的图片");
        }

        // 按日期和类型创建子目录
        String dateDir = new SimpleDateFormat("yyyy/MM/dd").format(new Date());
        String relativePath = type + "/" + dateDir;
        
        // 生成新文件名
        String newFileName = UUID.randomUUID().toString().replace("-", "") + suffix;
        
        // 完整的保存路径
        String absolutePath = System.getProperty("user.dir") + File.separator + uploadPath + relativePath;
        File destDir = new File(absolutePath);
        if (!destDir.exists()) {
            destDir.mkdirs();
        }

        try {
            // 保存文件
            File destFile = new File(absolutePath + File.separator + newFileName);
            file.transferTo(destFile);
            
            // 返回可访问的URL路径
            String url = "/uploads/" + relativePath + "/" + newFileName;
            return Result.success("上传成功", url);
        } catch (IOException e) {
            e.printStackTrace();
            return Result.error("文件上传失败：" + e.getMessage());
        }
    }

    /**
     * 批量上传文件
     */
    @PostMapping("/uploadBatch")
    public Result<?> uploadBatch(@RequestParam("files") MultipartFile[] files,
                                  @RequestParam(value = "type", defaultValue = "common") String type) {
        if (files == null || files.length == 0) {
            return Result.error("请选择要上传的文件");
        }

        String[] urls = new String[files.length];
        for (int i = 0; i < files.length; i++) {
            Result<?> result = upload(files[i], type);
            if (result.getCode() != 200) {
                return result;
            }
            urls[i] = (String) result.getData();
        }
        return Result.success("上传成功", urls);
    }

    /**
     * 检查是否为允许的图片类型
     */
    private boolean isAllowedImageType(String suffix) {
        return ".jpg".equals(suffix) || ".jpeg".equals(suffix) 
                || ".png".equals(suffix) || ".gif".equals(suffix);
    }
}
