package com.Rakesh.Testing.controller;

// import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.Rakesh.Testing.service.TestingService;
import com.Rakesh.Testing.model.DataModel;
import java.util.List;

// pagination 
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
// @CrossOrigin(origins ={
//     "http://localhost:5173",
//     "https://testersite-beryl.vercel.app/"
// } )
    
public class TestingController {
    private final TestingService testservice;

    public TestingController(TestingService testservice) {
        this.testservice = testservice;
    }

    @GetMapping("/name")
    public List<DataModel> Name() {
        return testservice.getAllTests();
    }

    @PostMapping
    public DataModel createModels(@RequestBody DataModel dataModel) {
        return testservice.createModel(dataModel);
    }


//Pagination 

    @GetMapping("/page")
    public Page<DataModel> getTodosPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size) {

        Pageable pageable = org.springframework.data.domain.PageRequest
                .of(page, size);
        return testservice.getTest(pageable);
    }

}
