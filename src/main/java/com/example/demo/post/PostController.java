package com.example.demo.post;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.user.User;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    
    private final PostRepository postRepository;


    // 投稿一覧を表示
    @GetMapping("/postlist")
    public String myPosts(Model model, HttpSession session) {

        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/user/login";
        }

        List<Post> posts = postService.findByUserSorted(loginUser);

        model.addAttribute("loginUser", loginUser);
        model.addAttribute("posts", posts);

        return "post/postlist";
    }



    // 新規投稿画面
    @GetMapping("/post/new")
    public String create(Model model, HttpSession session) {
        User loginUser = (User) session.getAttribute("loginUser");
        
        if (loginUser == null) {
        	return "redirect:/login";
        }
        
        model.addAttribute("newpost", new Post());
        
        return "post/newpost";
    }
    
    // 投稿を保存する
    @PostMapping("/post")
    public String save(@ModelAttribute NewPostForm form, HttpSession session) {
    	
    	User loginUser = (User) session.getAttribute("loginUser");

        Post post = new Post();
        post.setTitle(form.getTitle());
        post.setContent(form.getContent());
        post.setUser(loginUser);
        
        postService.save(post);

        return "redirect:/postlist";
    }
    
    @GetMapping("/post")
    public String redirectToList() {
        return "redirect:/postlist";
    }


    // 編集画面を開く
    @GetMapping("/post/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {

        Post post = postService.findById(id);

        EditPostForm form = new EditPostForm();
        form.setId(post.getId());
        form.setTitle(post.getTitle());
        form.setContent(post.getContent());

        model.addAttribute("editpost", form);

        return "post/editpost";
    }

    // 編集内容を保存
    @PostMapping("/post/{id}/edit")
    public String update(@PathVariable Long id, @ModelAttribute EditPostForm form) {

        postService.update(id, form.getTitle(), form.getContent());

        return "redirect:/postlist";
    }
    
    // 投稿を削除
    @GetMapping("/postlist/delete/{id}")
    public String delete (@PathVariable Long id) {
    	postRepository.deleteById(id);
    	return "redirect:/postlist";
    }
    
    // ホーム画面を表示
    @GetMapping("/")
	public String home(Model model, HttpSession session) {
		
		User loginUser = (User) session.getAttribute("loginUser");
		model.addAttribute("loginUser", loginUser);
		
		List<Post> posts = postService.findAllSorted();
		model.addAttribute("posts", posts);
		
		return ("home");
	}
}
