package ng.ourChemo.controllers;

import ng.ourChemo.data.models.Sale;
import ng.ourChemo.dto.CreateSaleRequest;
import ng.ourChemo.services.SalesService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/sales")
public class SalesController {

    private final SalesService salesService;

    public SalesController(SalesService salesService) {
        this.salesService = salesService;
    }

    @PostMapping
    public Sale createSale(@RequestBody CreateSaleRequest request) {
        return salesService.createSale(request);
    }

    @GetMapping
    public ArrayList<Sale> findAllSales() {
        return salesService.findAllSales();
    }
}
