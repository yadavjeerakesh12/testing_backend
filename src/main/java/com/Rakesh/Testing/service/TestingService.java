package com.Rakesh.Testing.service;
import com.Rakesh.Testing.repository.TestingRepo;
import java.util.List;
import org.springframework.stereotype.Service;
import com.Rakesh.Testing.model.DataModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
@Service 
public class TestingService {
    private final TestingRepo testingrepo ;
    public TestingService(TestingRepo testingrepo){
        this.testingrepo = testingrepo;
    }
    public List<DataModel>getAllTests(){
        return  testingrepo.findAll();
    }
    public DataModel createModel(DataModel dataModel){
        return  testingrepo.save(dataModel);
    }

//Pagination 
    public Page<DataModel> getTest(Pageable pageable) {
        return testingrepo.findAll(pageable);
    }

    
}
