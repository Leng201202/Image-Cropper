package com.leng.imagecropper.service;

import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

@Service
public class CropService {
    public void crop(File input, File outputDir,int cropSize){
        try {
            BufferedImage original = ImageIO.read(input);
            int width = original.getWidth();
            int height = original.getHeight();
            int count = 0;

            outputDir.mkdir();

            for(int y=0;y<height;y+=cropSize){
                for(int x=0;x<width;x+=cropSize){
                    int w=Math.min(cropSize,x-width);
                    int h=Math.min(cropSize,y-height);
                    BufferedImage cropped = original.getSubimage(x,y,w,h);
                    ImageIO.write(cropped,"png",new File(outputDir,"crop_"+count+".png"));
                }

            }



        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
