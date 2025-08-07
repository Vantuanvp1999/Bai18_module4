package com.baitap1;

import com.baitap1.entity.User;
import com.baitap1.entity.Weather;
import com.baitap1.repository.UserRepository;
import com.baitap1.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class BaiTap1Application implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(BaiTap1Application.class, args);
    }


    @Autowired
    private WeatherRepository weatherRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void run(String... args) {
        // Thêm dữ liệu mẫu
        weatherRepository.save(new Weather(null, "hanoi", "Trời nắng, 34 độ"));
        weatherRepository.save(new Weather(null, "danang", "Có mưa rào, 29 độ"));

        userRepository.save(new User(null, "client1", passwordEncoder.encode("123456")));
        userRepository.save(new User(null, "client2", passwordEncoder.encode("654321")));
    }
}