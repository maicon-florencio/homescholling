package br.com.homescholling.usecase.academic.enrollment.port.out;

import br.com.homescholling.usecase.academic.enrollment.event.EnrollmentCancelledEvent;

public interface EnrollmentCancelledEventPublisherOutputPort {
    void publish(EnrollmentCancelledEvent event);
}
