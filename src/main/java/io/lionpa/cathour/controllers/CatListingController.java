package io.lionpa.cathour.controllers;

import io.lionpa.cathour.dto.CatListingPreviewDTO;
import io.lionpa.cathour.dto.CreateCatListingDTO;
import io.lionpa.cathour.dto.MyCatListingPreviewDTO;
import io.lionpa.cathour.services.CatListingService;
import io.lionpa.cathour.util.Response;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static io.lionpa.cathour.util.Response.ok;

@RestController
@RequestMapping("api/cat-listing")
public class CatListingController {

    public CatListingService service;

    @Autowired
    public CatListingController(CatListingService service){
        this.service = service;
    }

    @GetMapping
    public Response<List<CatListingPreviewDTO>> getPreviews(
            @RequestParam("page") int page,
            @RequestParam("pageSize") int pageSize,
            @RequestParam(value = "sortBy", required = false) String sortBy,
            @RequestParam(value = "city", required = false) String city
    ){
        return service.getPreviews(page, pageSize, sortBy, city);
    }

    @GetMapping("/my")
    public Response<List<MyCatListingPreviewDTO>> getMyCatListingPreview(Authentication authentication){
        return service.getMyCatListingPreview(authentication);
    }

    @PostMapping
    public Response<?> create(
            @Valid @RequestBody CreateCatListingDTO createCatListing,
            Authentication authentication
    ){
        return service.create(createCatListing, authentication);
    }
}
