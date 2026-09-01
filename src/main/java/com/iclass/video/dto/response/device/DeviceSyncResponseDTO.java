package com.iclass.video.dto.response.device;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeviceSyncResponseDTO {
    private LocalDateTime serverTime;
    private List<VideoSyncInfo> playlist;
    private List<AdvertisementSyncInfo> advertisements;
    private DeviceConfigInfo config;
    private List<EventInfo> pendingEvents;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class VideoSyncInfo {
        private Integer id;
        private String name;
        private String urlVideo;
        private String thumbnail;
        private Integer duration;
        private Integer orden;
        private Long fileSize;
        private String checksum;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class AdvertisementSyncInfo {
        private Integer id;
        private String title;
        private String description;
        private LocalDate eventDate;
        private LocalTime eventTime;
        private LocalDate startDate;
        private LocalDate endDate;
        private Integer orden;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class DeviceConfigInfo {
        private Integer autoSyncInterval;
        private Boolean autoPlay;
        private Boolean loopPlayList;
        private Integer volume;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class EventInfo {
        private Long eventId;
        private String eventType;
        private LocalDateTime createdAt;
        private String message;
    }
}
