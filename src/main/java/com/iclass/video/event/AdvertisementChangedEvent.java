package com.iclass.video.event;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AdvertisementChangedEvent {
    private final Integer areaId;
    private final Integer userId;
}
