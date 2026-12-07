package com.chonnam.clu.satisfaction.controlles;

import com.chonnam.clu.filters.IsAuth;
import com.chonnam.clu.program.enums.Auth;
import com.chonnam.clu.satisfaction.models.SatisfactionTemplate;
import com.chonnam.clu.satisfaction.models.SatisfactionTemplateDetail;
import com.chonnam.clu.satisfaction.services.SatisfactionTemplateService;
import com.chonnam.clu.utils.NetWorkUtils;
import com.chonnam.clu.utils.SearchParam;
import com.chonnam.clu.utils.SearchParameterSet;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/satisfaction/template")
public class SatisfactionTemplateController {
    private final Logger LOG = LogManager.getLogger(SatisfactionTemplateController.class);

    @Autowired
    SatisfactionTemplateService satisfactionTemplateService;

    @IsAuth(isAuth = Auth.AUTH)
    @GetMapping()
    public <T> T findAll(@RequestParam Map<String, String> parameters, Pageable pageable) {
        return satisfactionTemplateService.findAll(parameters);
    }

    @IsAuth(isAuth = Auth.AUTH)
    @GetMapping("/{seq}")
    public SatisfactionTemplate findOneBySeq(HttpServletRequest req, @PathVariable Long seq) {
        return satisfactionTemplateService.findOneBySeq(seq);
    }

    @IsAuth(isAuth = Auth.AUTH)
    @PostMapping()
    public SatisfactionTemplate save(HttpServletRequest req, @RequestBody SatisfactionTemplate satisfactionTemplate){
        String clientIp=  NetWorkUtils.getClientIp(req);
        satisfactionTemplate.setInsertedIp(clientIp);
        return satisfactionTemplateService.save(satisfactionTemplate);
    }

    @IsAuth(isAuth = Auth.AUTH)
    @DeleteMapping("/{seq}")
    public void delete(HttpServletRequest req, @PathVariable Long seq) {
        satisfactionTemplateService.delete(seq);
    }
}
