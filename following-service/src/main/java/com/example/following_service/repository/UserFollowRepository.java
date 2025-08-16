package com.example.following_service.repository;

import com.example.following_service.model.UserFollow;
import com.example.following_service.model.UserFollowId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Repository
public interface UserFollowRepository extends JpaRepository<UserFollow, UserFollowId> {

   @Query("SELECT COUNT(uf) FROM UserFollow uf WHERE uf.id.followedId = :followedId")
    long followerCountByFollowedId(UUID followedId);

    @Transactional
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("DELETE FROM UserFollow uf WHERE uf.id.followerId = :userId OR uf.id.followedId = :userId")
    void deleteAllUserFollows(@Param("userId") UUID userId);

    @Query("SELECT uf.id.followerId FROM UserFollow uf WHERE uf.id.followedId = :followedId")
    List<UUID> getFollowerIds(@Param("followedId") UUID followedId);

//    @Query("SELECT uf.id.followedId FROM UserFollow uf WHERE uf.id.followerId = :followedId")
//    List<UUID> getFollowingIds(UUID followedId);

    @Query("SELECT COUNT(uf) FROM UserFollow uf WHERE uf.id.followedId = :userId")
    long getFollowerCount(UUID userId);

    @Query("SELECT COUNT(f) FROM UserFollow f WHERE f.id.followerId = :userId")
    long getFollowingCount(UUID userId);

    @Query("SELECT f.id.followedId FROM UserFollow f WHERE f.id.followerId = :followerId")
    Page<UUID> findFollowedIdsByFollowerId(@Param("followerId") UUID followerId, Pageable pageable);

    @Query("SELECT f.id.followerId FROM UserFollow f WHERE f.id.followedId = :followedId")
    Page<UUID> findFollowerIdsByFollowedId(@Param("followedId") UUID followedId, Pageable pageable);
}
