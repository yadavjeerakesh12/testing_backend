package com.Rakesh.Testing.repository;
import com.Rakesh.Testing.model.DataModel;
// import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
@Repository 
public interface TestingRepo extends JpaRepository<DataModel,Integer>{} // it's have already all those things pagination and all the stuff 

// @Repository 
// public class TestingRepo {
//     public List<DataModel> findAll(){
//         return List.of(
//             new DataModel("Rakesh", 25),
//             new DataModel("Rajesh", 85),
//             new DataModel("Ramesh", 45),
//             new DataModel("Raksha", 78)
//         );

//     }
// }
