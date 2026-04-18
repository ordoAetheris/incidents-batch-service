package com.incidents.batchservice.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.*;

/**
 * BUG: Allocates large byte[] buffers (2MB each) for "export".
 * G1 GC: object > 50% region size → humongous allocation → fragmentation → Full GC.
 * With -Xmx512m, region size = 256KB. 2MB buffer = 8 regions → humongous.
 */
@Service
public class HumongousExporter {
    private static final Logger log = LoggerFactory.getLogger(HumongousExporter.class);

    public byte[] exportData(int records) {
        // BUG: 2MB buffer per export call → humongous allocation in G1
        byte[] buffer = new byte[2 * 1024 * 1024]; // 2MB — >> 50% of G1 region
        Random random = new Random();
        for (int i = 0; i < records && i < buffer.length; i++) {
            buffer[i] = (byte) (random.nextInt(26) + 65);
        }
        log.debug("Exported {} records, buffer size: {} bytes", records, buffer.length);
        return buffer;
    }
}
