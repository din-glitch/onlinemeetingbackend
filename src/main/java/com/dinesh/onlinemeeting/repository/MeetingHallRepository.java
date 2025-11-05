package com.dinesh.onlinemeeting.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.dinesh.onlinemeeting.entity.MeetingsHalls;

public interface MeetingHallRepository extends JpaRepository<MeetingsHalls, Integer> {

}
