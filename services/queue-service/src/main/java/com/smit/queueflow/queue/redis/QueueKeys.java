package com.smit.queueflow.queue.redis;

final class QueueKeys {

    private QueueKeys() {}

    static String queue(String clinicId) {
        return "qf:{" + clinicId + "}:queue";
    }

    static String seq(String clinicId) {
        return "qf:{" + clinicId + "}:seq";
    }

    static String ticket(String clinicId, String ticketId) {
        return "qf:{" + clinicId + "}:ticket:" + ticketId;
    }

    static String idem(String clinicId, String key) {
        return "qf:{" + clinicId + "}:idem:" + key;
    }

    static String patient(String clinicId, String patientId) {
        return "qf:{" + clinicId + "}:patient:" + patientId;
    }
}