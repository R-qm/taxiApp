package com.example.taxiApp;

import com.example.taxiApp.repository.OrderRepository;
import com.example.taxiApp.service.TariffService;
import com.example.taxiApp.service.UserService;
import com.example.taxiApp.service.impl.OrderServiceImpl;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@RequiredArgsConstructor
@SpringBootTest
@ExtendWith(MockitoExtension.class)
class TaxiAppApplicationTests {

    @Mock
    private final OrderRepository orderRepository;
    @Mock
    private final UserService userService;
    @Mock
    private final TariffService tariffService;

    @InjectMocks
    private final OrderServiceImpl orderService;

	@Test
	void calculateDistanceTest() {

        String startL = "42.855469, 74.255342";
        String endL = "42.856740, 74.286329";

        Double distance =  orderService.calculateDistance(startL, endL);
        



	}

}
