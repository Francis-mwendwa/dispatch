package org.dispatch.main.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ServiceEntry {

    @EventListener (ApplicationReadyEvent.class)
    public void initializeArtifacts () {
        log.info("************ APPLICATION INITIALIZING ************");
    }


}
