package com.example.demo.user;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	
	private final UserRepository userRepository;
	
	
	
	// 全ユーザー取得
	public List<User> findAll(){
		return userRepository.findAll();
	}
	
	// IDでユーザー情報の取得
	public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
    }
	
	// ユーザーの削除
	public void delete(long id) {
		userRepository.deleteById(id);
	}
	
	
	// ユーザー情報の保存
    public User save(User user) {
        return userRepository.save(user);
    }
	
    // 新規で作成したユーザー情報の保存
	public void saveUser(String name) {
		User user = new User();
		user.setName(name);
		userRepository.save(user);
	}
	
	// nameでユーザー情報の取得
	public User findByName(String  name) {
        return userRepository.findByName(name).orElse(null);
    }

	// 登録される名前が重複していないか確認
	public void register(User user) {

	    if (userRepository.findByName(user.getName()) != null) {
	        throw new IllegalArgumentException("その名前はすでに使われています");
	    }

	    userRepository.save(user);
	}
}
