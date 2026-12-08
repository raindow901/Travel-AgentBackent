package com.test.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.test.entity.User;
import com.test.form.LoginForm;
import com.test.form.RegisterForm;
import com.test.result.ResponseEnum;
import com.test.service.LocationService;
import com.test.service.UserService;
import com.test.util.ResultVOUtil;
import com.test.vo.ResultVO;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author wjc
 * @since 2026-11-25
 */
@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private LocationService locationService;

    @GetMapping("/location")
    public ResultVO location(@RequestParam("fname") String fname,
                             @RequestParam("dname") String dname) {
        return locationService.geocodeSingle(fname, dname);
    }
    @PostMapping("/login")
    public ResultVO login(@RequestBody LoginForm loginForm){
        String username = loginForm.getUsername();
        String password = loginForm.getPassword();
        String captcha = loginForm.getCaptcha();
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",username);
        User user = userService.getOne(queryWrapper);
        if (user == null) return ResultVOUtil.fail(ResponseEnum.LOGIN_USER_NULL.getMsg());
        if (!user.getPassword().equals(password)) return ResultVOUtil.fail(ResponseEnum.LOGIN_PASSWORD_ERROR.getMsg());
        String captcha1 = map.get(CAPTCHA_KEY);
        if (!captcha1.equals(captcha)) return ResultVOUtil.fail(ResponseEnum.LOGIN_CAPTCHA_ERROR.getMsg());
        return ResultVOUtil.success(user);
    }

    @PostMapping("/register")
    public ResultVO register(@RequestBody RegisterForm registerForm){
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",registerForm.getUsername());
        User userName = this.userService.getOne(queryWrapper);
        if (userName != null) return ResultVOUtil.fail(ResponseEnum.REGISTER_EXISE_ERROR.getMsg());
        User user = new User();
        BeanUtils.copyProperties(registerForm,user);
        boolean save = this.userService.save(user);
        if (!save) return ResultVOUtil.fail(ResponseEnum.REGISTER_ERROR.getMsg());
        return ResultVOUtil.success(save);
    }

//设置公共对象
    private static final String CAPTCHA_KEY = "captcha";
    private static final int WIDTH = 120;
    private static final int HEIGHT = 40;
    private static final int CODE_LENGTH = 4;
    private static Map<String,String> map = new HashMap<>();
    private static final String CODE_CHARS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    //创造动态验证码
    @GetMapping("/captcha")
    //通过response将验证码图片返回给前端，通过request获取前端传进来的验证码文本
    public void getCaptcha(HttpServletRequest request, HttpServletResponse response) throws IOException {
        //设置响应头，防止浏览器缓存验证码图片
        response.setContentType("image/jpeg");
        response.setHeader("Pragma", "no-cache");
        response.setHeader("Cache-Control", "no-cache");
        response.setDateHeader("Expires", 0);
        //创建验证码图片
        BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        Graphics g = image.getGraphics();
        Random random = new Random();
        //设置验证码图片背景颜色为随机颜色
        g.setColor(getRandColor(200, 250));
        //设置验证码图片大小
        g.fillRect(0, 0, WIDTH, HEIGHT);
        //设置验证码图片中的字体
        g.setFont(new Font("Times New Roman", Font.ITALIC, 24));
        //设置验证码图片中的字体颜色为随机颜色
        g.setColor(getRandColor(160, 200));
        for (int i = 0; i < 155; i++) {
            int x = random.nextInt(WIDTH);
            int y = random.nextInt(HEIGHT);
            int xl = random.nextInt(12);
            int yl = random.nextInt(12);
            g.drawLine(x, y, x + xl, y + yl);
        }
        //生成验证码文本并塞进map里
        String sRand = "";
        for (int i = 0; i < CODE_LENGTH; i++) {
            String rand = String.valueOf(CODE_CHARS.charAt(random.nextInt(CODE_CHARS.length())));
            sRand += rand;
            g.setColor(new Color(20 + random.nextInt(110), 20 + random.nextInt(110), 20 + random.nextInt(110)));
            g.drawString(rand, 13 * i + 20, 28);
        }
        map.put(CAPTCHA_KEY, sRand);
        //将验证码图片返回给前端
        g.dispose();
        ServletOutputStream out = response.getOutputStream();
        ImageIO.write(image, "JPEG", out);
        out.flush();
        out.close();
    }
        //生成随机颜色
        private Color getRandColor(int fc, int bc) {
            Random random = new Random();
            if (fc > 255) fc = 255;
            if (bc > 255) bc = 255;
            int r = fc + random.nextInt(bc - fc);
            int g = fc + random.nextInt(bc - fc);
            int b = fc + random.nextInt(bc - fc);
            return new Color(r, g, b);
        }
    }