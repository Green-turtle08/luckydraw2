package com.greentortoise.luckydraw2.Service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.greentortoise.luckydraw2.Entity.Hardware;
import com.greentortoise.luckydraw2.Entity.Resource;
import com.greentortoise.luckydraw2.Repository.ResourceMapper;
import com.greentortoise.luckydraw2.others.BusinessException;

import lombok.extern.slf4j.Slf4j;
@Slf4j
@Service
public class ResourceService {
    private final ResourceMapper mapper;
    public ResourceService(ResourceMapper mapper){
        this.mapper = mapper;
    }

    @Transactional
    public Resource getResource(int user_id){
        if(user_id>0){
            Resource resource = mapper.getResource(user_id);
            if(resource!=null){
                return resource;
            }else{
                log.error("Could not find the resource");    
                throw new BusinessException("NO_ENTITY", "Could not find the resource");
            }
        }
        log.error("How could you submit a nagetive number?");
        throw new BusinessException("SC_INTERNAL_SERVER_ERROR", "Why it is nagetive?");
    }

    @Transactional
    public Hardware getHardware(int user_id){
        if(user_id>0){
            Hardware hardware = mapper.getHardware(user_id);
            if(hardware!=null){
                return hardware;
            }else{
                log.error("Could not find the hardware infomation");    
                throw new BusinessException("NO_ENTITY", "Could not find the hardware infomation");
            }
        }
        log.error("How could you submit a nagetive number?");
        throw new BusinessException("SC_INTERNAL_SERVER_ERROR", "Why it is nagetive?");
    }

    @Transactional 
    public boolean updateResource(Resource resource){
        int line = mapper.updateResource(resource);
        if(line>0){return true;}
        else{
            log.error("Fail to update resource");
            return false;
        }
    }

    @Transactional 
    public boolean updateHardware(Hardware hardware){
        int line = mapper.updateHardware(hardware);
        if(line>0){return true;}
        else{
            log.error("Fail to update hardware infomation");
            return false;
        }
    }
}
