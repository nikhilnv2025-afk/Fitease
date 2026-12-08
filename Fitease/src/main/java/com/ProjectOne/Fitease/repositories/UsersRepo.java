package com.ProjectOne.Fitease.repositories;

import com.ProjectOne.Fitease.models.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepo extends JpaRepository<Users,String> {
}
