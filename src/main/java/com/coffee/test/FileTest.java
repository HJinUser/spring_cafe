package com.coffee.test;

import java.io.File;

//놀라지마세요 우리의 자바 실력을 키우기 위한 작업 공간 입니다.
//선생님이 우리의 자바 실력을 알아차리셨어요 망햇당
public class FileTest {
    public static void main(String[] args) { //메인은 메소드인데 메소드에는 지역변수만 들어갈 수 있음.(private 안됨)
        final String imageFolder = "c:\\shop\\images";
        //역슬레시는 하나만 적으면 따로 기능이 있어서 경로를 표현할때는 두개를 적어야한다.
        // \n : 엔터   \t : 탭
        File folder = new File(imageFolder);

        if(folder.exists()){
            if(folder.isDirectory()){
                System.out.println("폴더");

                File[] imageList = folder.listFiles();

                for(File one : imageList){
                    if(one.isFile()){
                        if(one.getName().endsWith(".jpg")){
//                            int end_index = one.getName().indexOf(".");
                            int end_index = one.getName().lastIndexOf(".");
                            String filename = one.getName().substring(0, end_index);
                            System.out.println(filename);

                            String extension = one.getName().substring(end_index+1);
                            System.out.println(extension);
                        }
                    }
                }
            }else{
                System.out.println("파일");
            }
        }else{
            System.out.println("존재하지 않는 폴더입니다.");
        }


    }
}
