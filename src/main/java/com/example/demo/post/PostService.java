package com.example.demo.post;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.user.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    // 全投稿取得
    public List<Post> findAll() {
        return postRepository.findAll();
    }

    // ID で投稿取得
    public Post findById(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Post not found: " + id));
    }

    // 新規投稿保存
    public Post save(Post post) {
        return postRepository.save(post);
    }

    // 編集したものを保存
    public void update(Long id, String title, String content) {

        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("投稿が見つかりません"));

        post.setTitle(title);
        post.setContent(content);

        postRepository.save(post);
    }
    
    // 投稿削除
    public void delete(Long id) {
        postRepository.deleteById(id);
    }
    
    
    // ユーザーが作成した投稿をリポジトリから取ってくる
    public List<Post> findByUserSorted(User user) {
        return postRepository.findByUserOrderByCreatedAtDesc(user);
    }

    
    // リポジトリからとってきた投稿を新しい順に並び替える
    public List<Post> findAllSorted(){
    	return postRepository.findAllByOrderByCreatedAtDesc();
    }
}
