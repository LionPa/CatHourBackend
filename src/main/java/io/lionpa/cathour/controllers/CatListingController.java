package io.lionpa.cathour.controllers;

import io.lionpa.cathour.dto.CatListingDTO;
import io.lionpa.cathour.dto.CatListingPreviewDTO;
import io.lionpa.cathour.dto.CreateCatListingDTO;
import io.lionpa.cathour.dto.MyCatListingPreviewDTO;
import io.lionpa.cathour.models.CatListing;
import io.lionpa.cathour.services.CatListingService;
import io.lionpa.cathour.util.Response;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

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

    @GetMapping("/{id}")
    public Response<CatListingDTO> getCatListing(Authentication authentication, @PathVariable UUID id){
        System.out.println(id);
        return service.getCatListing(authentication, id);
    }

    @PostMapping
    public Response<?> create(
            @Valid @RequestBody CreateCatListingDTO createCatListing,
            Authentication authentication
    ){
        return service.create(createCatListing, authentication);
    }
}
