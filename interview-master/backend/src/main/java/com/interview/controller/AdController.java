package com.interview.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.interview.common.result.Result;
import com.interview.entity.Ad;
import com.interview.entity.AdPosition;
import com.interview.mapper.AdMapper;
import com.interview.mapper.AdPositionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/ads")
public class AdController {

    @Autowired
    private AdMapper adMapper;

    @Autowired
    private AdPositionMapper positionMapper;

    @GetMapping("/positions/{code}")
    public Result<Ad> getAdByPosition(@PathVariable String code) {
        AdPosition position = positionMapper.selectOne(
            new LambdaQueryWrapper<AdPosition>().eq(AdPosition::getCode, code)
        );
        if (position == null) {
            return Result.success(null);
        }
        LocalDate today = LocalDate.now();
        List<Ad> ads = adMapper.selectList(
            new LambdaQueryWrapper<Ad>()
                .eq(Ad::getStatus, 2)
                .le(Ad::getStartDate, today)
                .ge(Ad::getEndDate, today)
                .orderByDesc(Ad::getCreatedAt)
                .last("LIMIT 1")
        );
        if (ads.isEmpty()) {
            return Result.success(null);
        }
        Ad ad = ads.get(0);
        ad.setShowCount(ad.getShowCount() != null ? ad.getShowCount() + 1 : 1);
        adMapper.updateById(ad);
        return Result.success(ad);
    }

    @GetMapping("/positions")
    public Result<List<AdPosition>> getAllPositions() {
        return Result.success(positionMapper.selectList(null));
    }
}
