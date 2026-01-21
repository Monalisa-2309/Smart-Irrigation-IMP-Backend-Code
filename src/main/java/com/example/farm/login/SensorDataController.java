package com.example.farm.login;

//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.domain.Sort;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@CrossOrigin(origins = "*")
//@RestController
//@RequestMapping("/api/sensor-data")
//public class SensorDataController {
//
//    private static final Logger logger = LoggerFactory.getLogger(SensorDataController.class);
//
//    @Autowired
//    private SensorDataRepository sensorDataRepository;
//
//    @PostMapping("/post")
//    public ResponseEntity<String> receiveSensorData(@RequestBody SensorData sensorData) {
//        logger.info("Received sensor data: Temperature = {}, Humidity = {}, Soil Moisture = {}, Relay State = {}",
//                sensorData.getTemperature(), sensorData.getHumidity(), sensorData.getSoilMoisture(), sensorData.isRelayState());
//
//        sensorDataRepository.save(sensorData);
//        return ResponseEntity.ok("Data received successfully!");
//    }
//
//    @GetMapping("/latest")
//    public ResponseEntity<?> getLatestSensorData() {
//        SensorData latestData = sensorDataRepository.findTopByOrderByIdDesc();
//        if (latestData == null) {
//            return ResponseEntity.status(404).body("No sensor data available.");
//        }
//        return ResponseEntity.ok(latestData);
//    }
//
//    @GetMapping("/alldata")
//    public ResponseEntity<List<SensorData>> getAllSensorData(
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "10") int size) {
//
//        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
//        Page<SensorData> dataPage = sensorDataRepository.findAll(pageable);
//
//        return ResponseEntity.ok(dataPage.getContent());
//    }
//}

//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.io.InputStreamResource;
//import org.springframework.data.domain.*;
//import org.springframework.http.*;
//import org.springframework.web.bind.annotation.*;
//
//import java.io.ByteArrayInputStream;
//import java.io.ByteArrayOutputStream;
//import java.io.PrintWriter;
//import java.util.List;
//
//@CrossOrigin(origins = "*")
//@RestController
//@RequestMapping("/api/sensor-data")
//public class SensorDataController {
//
//    private static final Logger logger = LoggerFactory.getLogger(SensorDataController.class);
//
//    @Autowired
//    private SensorDataRepository sensorDataRepository;
//
//    // ✅ POST with preprocessing (data cleaning)
//    @PostMapping("/post")
//    public ResponseEntity<String> receiveSensorData(@RequestBody SensorData sensorData) {
//        logger.info("Received sensor data: Temp = {}, Humi = {}, Moist = {}, Relay = {}",
//                sensorData.getTemperature(), sensorData.getHumidity(), sensorData.getSoilMoisture(), sensorData.isRelayState());
//
//        // 🔍 Basic data cleaning / preprocessing
//        if (sensorData.getTemperature() < -10 || sensorData.getTemperature() > 60 ||
//            sensorData.getHumidity() < 0 || sensorData.getHumidity() > 100 ||
//            sensorData.getSoilMoisture() < 0 || sensorData.getSoilMoisture() > 100) {
//            logger.warn("Sensor data out of acceptable range. Skipping save.");
//            return ResponseEntity.badRequest().body("Invalid sensor data. Not saved.");
//        }
//
//        sensorDataRepository.save(sensorData);
//        return ResponseEntity.ok("Data received and stored successfully!");
//    }
//
//    // ✅ Get latest record
//    @GetMapping("/latest")
//    public ResponseEntity<?> getLatestSensorData() {
//        SensorData latestData = sensorDataRepository.findTopByOrderByIdDesc();
//        if (latestData == null) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No sensor data available.");
//        }
//        return ResponseEntity.ok(latestData);
//    }
//
//    // ✅ Paginated data
//    @GetMapping("/alldata")
//    public ResponseEntity<List<SensorData>> getAllSensorData(
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "10") int size) {
//
//        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
//        Page<SensorData> dataPage = sensorDataRepository.findAll(pageable);
//
//        return ResponseEntity.ok(dataPage.getContent());
//    }
//
//    // ✅ CSV Export
//    @GetMapping("/export")
//    public ResponseEntity<InputStreamResource> exportSensorDataToCSV() {
//        List<SensorData> dataList = sensorDataRepository.findAll(Sort.by("id").ascending());
//
//        ByteArrayOutputStream out = new ByteArrayOutputStream();
//        PrintWriter writer = new PrintWriter(out);
//
//        // CSV Header
//        writer.println("ID,Temperature,Humidity,SoilMoisture,RelayState,Timestamp");
//
//        for (SensorData data : dataList) {
//            writer.printf("%d,%.2f,%.2f,%d,%s,%s\n",
//                    data.getId(),
//                    data.getTemperature(),
//                    data.getHumidity(),
//                    data.getSoilMoisture(),
//                    data.isRelayState() ? "ON" : "OFF",
//                    data.getTimestamp());
//        }
//
//        writer.flush();
//
//        InputStreamResource file = new InputStreamResource(new ByteArrayInputStream(out.toByteArray()));
//
//        return ResponseEntity.ok()
//                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=sensor_data.csv")
//                .contentType(MediaType.parseMediaType("text/csv"))
//                .body(file);
//    }
//}



//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.io.InputStreamResource;
//import org.springframework.data.domain.*;
//import org.springframework.http.*;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.client.RestTemplate;
//
//import java.io.ByteArrayInputStream;
//import java.io.ByteArrayOutputStream;
//import java.io.PrintWriter;
//import java.time.LocalDateTime;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@CrossOrigin(origins = "*")
//@RestController
//@RequestMapping("/api/sensor-data")
//public class SensorDataController {
//
//    private static final Logger logger = LoggerFactory.getLogger(SensorDataController.class);
//
//    @Autowired
//    private SensorDataRepository sensorDataRepository;
//
//    /* ────────────────────────────────────────────────────────────────
//       1)  Helper – call Flask ML API and get relay prediction
//       ──────────────────────────────────────────────────────────────── */
//    private Integer getRelayPredictionFromML(SensorData data) {
//        try {
//            RestTemplate restTemplate = new RestTemplate();
//
//            Map<String, Object> payload = new HashMap<>();
//            payload.put("temperature", data.getTemperature());
//            payload.put("humidity",    data.getHumidity());
//            payload.put("soilMoisture",data.getSoilMoisture());
//
//            HttpHeaders headers = new HttpHeaders();
//            headers.setContentType(MediaType.APPLICATION_JSON);
//
//            ResponseEntity<Map> resp = restTemplate.postForEntity(
//                    "http://localhost:5000/predict",
//                    new HttpEntity<>(payload, headers),
//                    Map.class);
//
//            if (resp.getStatusCode().is2xxSuccessful() && resp.getBody() != null) {
//                Object relayObj = resp.getBody().get("relay");
//                return (relayObj instanceof Integer)
//                       ? (Integer) relayObj
//                       : Integer.parseInt(relayObj.toString());
//            }
//        } catch (Exception ex) {
//            logger.error("❌ ML prediction call failed: {}", ex.getMessage());
//        }
//        return null; // if ML service is down or error occurs
//    }
//
//    /* ────────────────────────────────────────────────────────────────
//       2)  POST – receive data, validate, call ML, save & respond
//       ──────────────────────────────────────────────────────────────── */
//    @PostMapping("/post")
//    public ResponseEntity<String> receiveSensorData(@RequestBody SensorData sensorData) {
//
//        logger.info("📥 Incoming: T={}°C, H={}%, M={}%, relay(raw)={}",
//                sensorData.getTemperature(),
//                sensorData.getHumidity(),
//                sensorData.getSoilMoisture(),
//                sensorData.isRelayState());
//
//        /* Basic range‑check */
//        if (sensorData.getTemperature() < -10 || sensorData.getTemperature() > 60 ||
//            sensorData.getHumidity()    <   0 || sensorData.getHumidity()    > 100 ||
//            sensorData.getSoilMoisture()<   0 || sensorData.getSoilMoisture()> 100) {
//            return ResponseEntity.badRequest().body("Invalid sensor values – out of range.");
//        }
//
//        /* Call the ML model */
//        Integer predictedRelay = getRelayPredictionFromML(sensorData);
//        if (predictedRelay != null) {
//            sensorData.setRelayState(predictedRelay == 1);          // true = ON
//            logger.info("🤖 ML decided relay should be {}", sensorData.isRelayState() ? "ON" : "OFF");
//        } else {
//            logger.warn("ML service unreachable – keeping incoming relay value.");
//        }
//
//        /* Timestamp (if not already set in entity) */
//        if (sensorData.getTimestamp() == null) {
//            sensorData.setTimestamp(LocalDateTime.now());
//        }
//
//        sensorDataRepository.save(sensorData);
//        return ResponseEntity.ok("Stored with ML decision: relay "
//                                 + (sensorData.isRelayState() ? "ON" : "OFF"));
//    }
//
//    /* ────────────────── ordinary GET endpoints (unchanged) ────────────────── */
//
//    @GetMapping("/latest")
//    public ResponseEntity<?> getLatestSensorData() {
//        SensorData latest = sensorDataRepository.findTopByOrderByIdDesc();
//        if (latest == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No data.");
//        return ResponseEntity.ok(latest);
//    }
//
//    @GetMapping("/alldata")
//    public ResponseEntity<List<SensorData>> getAllSensorData(
//            @RequestParam(defaultValue = "0") int page,
//            @RequestParam(defaultValue = "10") int size) {
//
//        Pageable pg = PageRequest.of(page, size, Sort.by("id").descending());
//        return ResponseEntity.ok(sensorDataRepository.findAll(pg).getContent());
//    }
//
//    @GetMapping("/export")
//    public ResponseEntity<InputStreamResource> exportCSV() {
//        List<SensorData> list = sensorDataRepository.findAll(Sort.by("id").ascending());
//        ByteArrayOutputStream out = new ByteArrayOutputStream();
//        try (PrintWriter w = new PrintWriter(out)) {
//            w.println("ID,Temperature,Humidity,SoilMoisture,RelayState,Timestamp");
//            list.forEach(d -> w.printf("%d,%.2f,%.2f,%d,%d,%s%n",
//                    d.getId(), d.getTemperature(), d.getHumidity(),
//                    d.getSoilMoisture(), d.isRelayState() ? 1 : 0, d.getTimestamp()));
//        }
//        InputStreamResource file = new InputStreamResource(new ByteArrayInputStream(out.toByteArray()));
//        return ResponseEntity.ok()
//                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=sensor_data.csv")
//                .contentType(MediaType.parseMediaType("text/csv"))
//                .body(file);
//    }
//}
//


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/sensor-data")
public class SensorDataController {

    private static final Logger logger = LoggerFactory.getLogger(SensorDataController.class);

    @Autowired
    private SensorDataRepository sensorDataRepository;

    // ────────────────────────────────────────────────────────────────
    // 1) Helper – Call Flask ML API and get relay prediction
    // ────────────────────────────────────────────────────────────────
    private Integer getRelayPredictionFromML(SensorData data) {
        try {
            RestTemplate restTemplate = new RestTemplate();

            Map<String, Object> payload = new HashMap<>();
            payload.put("temperature", data.getTemperature());
            payload.put("humidity", data.getHumidity());
            payload.put("soil_moisture", data.getSoilMoisture());  // ✅ FIXED: match Flask key

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            ResponseEntity<Map> resp = restTemplate.postForEntity(
                    "http://localhost:5000/predict",
                    new HttpEntity<>(payload, headers),
                    Map.class);

            if (resp.getStatusCode().is2xxSuccessful() && resp.getBody() != null) {
                Object pumpVal = resp.getBody().get("pump");  // ✅ FIXED: get "pump" not "relay"
                return "ON".equalsIgnoreCase(pumpVal.toString()) ? 1 : 0;  // ✅ FIXED: handle ON/OFF
            }
        } catch (Exception ex) {
            logger.error("❌ ML prediction call failed: {}", ex.getMessage());
        }
        return null;  // return null on error
    }

    // ────────────────────────────────────────────────────────────────
    // 2) POST – Receive, validate, call ML, save & respond
    // ────────────────────────────────────────────────────────────────
    @PostMapping("/post")
    public ResponseEntity<String> receiveSensorData(@RequestBody SensorData sensorData) {

        logger.info("📥 Incoming: T={}°C, H={}%, M={}%, relay(raw)={}",
                sensorData.getTemperature(),
                sensorData.getHumidity(),
                sensorData.getSoilMoisture(),
                sensorData.isRelayState());

        // Basic input validation
        if (sensorData.getTemperature() < -10 || sensorData.getTemperature() > 60 ||
            sensorData.getHumidity() < 0 || sensorData.getHumidity() > 100 ||
            sensorData.getSoilMoisture() < 0 || sensorData.getSoilMoisture() > 100) {
            return ResponseEntity.badRequest().body("Invalid sensor values – out of range.");
        }

        // ML decision
        Integer predictedRelay = getRelayPredictionFromML(sensorData);
        if (predictedRelay != null) {
            sensorData.setRelayState(predictedRelay == 1);  // true = ON
            logger.info("🤖 ML decided relay should be {}", sensorData.isRelayState() ? "ON" : "OFF");
        } else {
            logger.warn("⚠️ ML service unreachable – using provided relay state.");
        }

        // Set timestamp if missing
        if (sensorData.getTimestamp() == null) {
            sensorData.setTimestamp(LocalDateTime.now());
        }

        sensorDataRepository.save(sensorData);
        return ResponseEntity.ok("✅ Stored with ML decision: relay " +
                (sensorData.isRelayState() ? "ON" : "OFF"));
    }

    // ────────────────── Ordinary GET Endpoints ──────────────────

    @GetMapping("/latest")
    public ResponseEntity<?> getLatestSensorData() {
        SensorData latest = sensorDataRepository.findTopByOrderByIdDesc();
        if (latest == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No data.");
        return ResponseEntity.ok(latest);
    }

    @GetMapping("/alldata")
    public ResponseEntity<List<SensorData>> getAllSensorData(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pg = PageRequest.of(page, size, Sort.by("id").descending());
        return ResponseEntity.ok(sensorDataRepository.findAll(pg).getContent());
    }

    @GetMapping("/export")
    public ResponseEntity<InputStreamResource> exportCSV() {
        List<SensorData> list = sensorDataRepository.findAll(Sort.by("id").ascending());
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try (PrintWriter w = new PrintWriter(out)) {
            w.println("ID,Temperature,Humidity,SoilMoisture,RelayState,Timestamp");
            list.forEach(d -> w.printf("%d,%.2f,%.2f,%d,%d,%s%n",
                    d.getId(), d.getTemperature(), d.getHumidity(),
                    d.getSoilMoisture(), d.isRelayState() ? 1 : 0, d.getTimestamp()));
        }

        InputStreamResource file = new InputStreamResource(new ByteArrayInputStream(out.toByteArray()));
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=sensor_data.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(file);
    }
}

