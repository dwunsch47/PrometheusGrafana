package dwunsch.petproject.prometheusgrafana.Controller;

import dwunsch.petproject.prometheusgrafana.RamConsumer;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/")
public class CustomController {
    private final Counter requestCounter;
    private final RamConsumer ramConsumer = new RamConsumer();

    public CustomController(MeterRegistry meterRegistry) {
        this.requestCounter = meterRegistry.counter("custom_requests_count", "endpoint", "/custom-endpoint");
    }

    @GetMapping("404")
    public void FZF() {
        requestCounter.increment();
        throw new ResponseStatusException(HttpStatusCode.valueOf(404));
    }

    @GetMapping("200")
    public void TZT() {
        requestCounter.increment();
        throw new ResponseStatusException(HttpStatusCode.valueOf(200));
    }

    @GetMapping("500")
    public void FZZ() {
        requestCounter.increment();
        throw new ResponseStatusException(HttpStatusCode.valueOf(500));
    }

    @GetMapping("custom-endpoint")
    public int customEndpoint() {
        return (int) requestCounter.count();
    }

    @GetMapping("trigger-ram")
    public void triggerRam() {
        ramConsumer.consumeRam(5_000_000);
    }

    @GetMapping("clear-ram")
    public void clearRam() {
        ramConsumer.clearRam();
        System.gc();
    }
}
