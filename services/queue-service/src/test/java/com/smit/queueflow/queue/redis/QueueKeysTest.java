package com.smit.queueflow.queue.redis;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class QueueKeysTest {

    @Test
    void queueKey() {
        assertEquals("qf:{clinic-101}:queue", QueueKeys.queue("clinic-101"));
    }

    @Test
    void seqKey() {
        assertEquals("qf:{clinic-101}:seq", QueueKeys.seq("clinic-101"));
    }

    @Test
    void ticketKey() {
        assertEquals("qf:{clinic-101}:ticket:t-9f2a", QueueKeys.ticket("clinic-101", "t-9f2a"));
    }

    @Test
    void idemKey() {
        assertEquals("qf:{clinic-101}:idem:req-abc123", QueueKeys.idem("clinic-101", "req-abc123"));
    }

    @Test
    void patientKey() {
        assertEquals("qf:{clinic-101}:patient:p-501", QueueKeys.patient("clinic-101", "p-501"));
    }
}