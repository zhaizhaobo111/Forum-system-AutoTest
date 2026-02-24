package test;

import common.Utils;

import java.io.IOException;

public class test {
    public static void main(String[] args) throws IOException, InterruptedException {
        loginPage loginPage = new loginPage();
        registerPage registerPage = new registerPage();
        homepage homepage=new homepage();
        notificationPage notificationPage=new notificationPage();
        my_postPage my_postPage=new my_postPage();
        personal_centerPage personal_centerPage=new personal_centerPage();
        postPage postPage=new postPage();
        //注册页面
        /*registerPage.registerPageLoadRight();
        registerPage.registerFail();
        registerPage.registerSuc();*/

        //登录页面
        loginPage.loginPageLoadRight();
        loginPage.loginFail();
        loginPage.loginSuc();

        //首页页面
        homepage.homepageElement();
        homepage.jumpPostPage();
        homepage.notificationPage();

        //消息页面
        notificationPage.notificationPage_Elemment();
        notificationPage.replySuc();
        notificationPage.replyFil();


        //我的帖子页面
       my_postPage.my_postPageElement();
        my_postPage.jumpOtherPost();
        my_postPage.publicNewPost();




        //个人中心页面
        personal_centerPage.jumpPersonal_centerPage();



        //帖子页面
        postPage.replyToPost();
        postPage.postEdit();
        //postPage.postDelete();

        //退出页面
        Utils.quit();
    }
}
