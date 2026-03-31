package com.mo.aiagent.tools;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class FileOperationToolTest {

    @Test
    public void testReadFile() {
        FileOperationTool tool = new FileOperationTool();
        String fileName = "基金理财.txt";
        String result = tool.readFile(fileName);
        System.out.println("File read result: " + result);
        assertNotNull(result);
    }

    @Test
    public void testWriteFile() {
        FileOperationTool tool = new FileOperationTool();
        String fileName = "基金理财.txt";
        String content = "本篇主要解决新手对黄金基金产品形式的疑惑，帮助你选对工具。";
        String result = tool.writeFile(fileName, content);
        System.out.println("File write result: " + result);
        assertNotNull(result);
    }
}