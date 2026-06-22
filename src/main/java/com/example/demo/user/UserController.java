package com.example.demo.user;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {
	
	//UserServiceを注入
	private final UserService userService;
	public UserController(UserService userService) {
        this.userService = userService;
    }
	
	
	//ユーザーページの表示//
	@GetMapping("/userlist")
	public String userindex() {
		return ("user/userlist");
	}

	//新規登録画面の表示//
	@GetMapping("/user/signup")
	public String signup(Model model) {
	    model.addAttribute("signupForm", new SignupForm());
	    return "user/signup";
	}
	
	//ユーザー情報をServiceに渡す//
	@PostMapping("/user/signup")
	public String signup(@ModelAttribute("signupForm") User signupForm,
	                     Model model) {

	    try {
	        userService.register(signupForm);
	    } catch (IllegalArgumentException e) {
	        model.addAttribute("errorMessage", e.getMessage());
	        return "user/signup"; // ← register.html に戻す
	    }

	    return "redirect:/login";
	}

	
	//ログイン//
	@GetMapping("/user/login")
	public String login(Model model) {
	    model.addAttribute("loginForm", new LoginForm());
	    
	    return "user/login";
	}
	
	
	//ログイン後、投稿一覧へ//
	@PostMapping("/user/login")
	public String loginPost(@ModelAttribute LoginForm loginForm, 
			Model model, HttpSession session) {
		
		User user = userService.findByName(loginForm.getName());
		
		if (user == null) {
			model.addAttribute("errorMessage", "ユーザー名が正しくありません");
			model.addAttribute("loginForm", new LoginForm());
			return "user/login";
		}
		session.setAttribute("loginUser", user);
		return "redirect:/postlist";
	}
	
	//ログアウト//
	@GetMapping("/logout")
	public String logout(HttpSession session) {
	    session.invalidate();
	    
	    return "redirect:";
	}
	
	/*
	//重複しているかの確認//
	@PostMapping("/register")
	public String register(@ModelAttribute User user, Model model) {

	    try {
	        userService.register(user);
	    } catch (IllegalArgumentException e) {
	        model.addAttribute("errorMessage", e.getMessage());
	        return "user/register"; // 登録画面に戻す
	    }

	    return "redirect:/login";
	}
	*/

}
