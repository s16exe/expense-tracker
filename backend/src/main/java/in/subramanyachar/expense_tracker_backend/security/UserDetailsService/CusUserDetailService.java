package in.subramanyachar.expense_tracker_backend.security.UserDetailsService;

import in.subramanyachar.expense_tracker_backend.model.MainUserModel;
import in.subramanyachar.expense_tracker_backend.repository.MainUserModelRepository;
import in.subramanyachar.expense_tracker_backend.security.UserDetails.UserMain;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class CusUserDetailService implements UserDetailsService {

    @Autowired
    private MainUserModelRepository userModelRepository;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Optional<MainUserModel> mainUserModel = userModelRepository.findByEmail(email);
        // Safely handle Optional: convert to UserMain or throw
        if(mainUserModel.isPresent()){
            return new UserMain(mainUserModel.get());
        }
        return null;
    }
}
