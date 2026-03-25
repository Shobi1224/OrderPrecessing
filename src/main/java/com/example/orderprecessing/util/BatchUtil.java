package com.example.orderprecessing.util;

import com.example.orderprecessing.entity.OrderRecord;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class BatchUtil {

    public List<List<OrderRecord>> split(List<OrderRecord> list, int batchSize) {

        List<List<OrderRecord>> batches = new ArrayList<>();

        for (int i = 0; i < list.size(); i += batchSize) {
            batches.add(list.subList(i, Math.min(i + batchSize, list.size())));
        }

        return batches;
    }
}
