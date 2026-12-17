package com.wuwu.basic.servlet;

import com.wuwu.basic.bean.ApplicationRecord;
import com.wuwu.basic.bean.BorrowCard;
import com.wuwu.basic.bean.ClassRoom;
import com.wuwu.basic.service.IApplicationRecordService;
import com.wuwu.basic.service.IBorrowCardService;
import com.wuwu.basic.service.IClassRoomService;
import com.wuwu.basic.service.impl.ApplicationRecordServiceImpl;
import com.wuwu.basic.service.impl.BorrowCardService;
import com.wuwu.basic.service.impl.ClassRoomServiceImpl;
import com.wuwu.sys.bean.SysUser;
import com.wuwu.sys.servlet.BaseServlet;
import com.wuwu.sys.utils.Constant;
import com.wuwu.sys.utils.StringUtils;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.Date;

@WebServlet(name = "applicationRecordServlet",urlPatterns = {"/basic/applicationRecordServlet"})
public class ApplicationRecordServlet extends BaseServlet {
    private IApplicationRecordService service = new ApplicationRecordServiceImpl();
    private IBorrowCardService cardService = new BorrowCardService();
    private IClassRoomService classRoomService = new ClassRoomServiceImpl();

    @Override
    public void list(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        super.list(req, resp);
        service.listPage(pageUtils,getCurrentLoginUser(req,resp));
        req.setAttribute(Constant.LIST_PAGE_UTILS,pageUtils);
        req.getRequestDispatcher("/basic/applyRecord/list.jsp").forward(req,resp);
    }

    @Override
    public void saveOrUpdatePage(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }

    /**
     * 结束使用教室，恢复状态信息
     * @param req
     * @param resp
     * @throws Exception
     */
    public void backClass(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String id = req.getParameter(Constant.PARAMETER_ID);
        //根据id查询出对应的申请记录信息
        ApplicationRecord entity = service.findById(Integer.parseInt(id));
        entity.setEndtime(new Date()); //设置归还的时间
        service.updateById(entity);
        //还需要更新 教室的信息和凭证卡的状态
        ClassRoom classRoom = classRoomService.findById(entity.getClassid());
        classRoom.setState(0);
        classRoomService.updateById(classRoom);

        BorrowCard card = cardService.findById(entity.getCardid());
        card.setState(0);
        cardService.updateById(card);

        PrintWriter writer = resp.getWriter();
        writer.write("ok");
        writer.flush();
    }

    @Override
    public void saveOrUpdate(HttpServletRequest req, HttpServletResponse resp) throws Exception {
        String classId = req.getParameter("classId");
        String cardId = req.getParameter("cardId");
        String id = req.getParameter(Constant.PARAMETER_ID);
        SysUser currentLoginUser = this.getCurrentLoginUser(req,resp);
        ApplicationRecord entity = new ApplicationRecord();
        if(StringUtils.isNotEmpty(cardId)){
            //凭证卡不为空
            BorrowCard card = cardService.findById(Integer.parseInt(cardId));
            entity.setCardid(card.getId());
            entity.setStuname(card.getStuname());
            entity.setUserid(card.getUserid());
            if(StringUtils.isEmpty(id)){
                //是添加申请记录，那么需要同步更新凭证卡的状态
                card.setState(1);
                cardService.updateById(card);
            }
        }
        if(StringUtils.isNotEmpty(classId)){
            ClassRoom classRoom = classRoomService.findById(Integer.parseInt(classId));
            entity.setClassid(classRoom.getId());
            entity.setClassname(classRoom.getName());
            if(StringUtils.isEmpty(id)){
                //是添加申请记录，那么需要同步更新凭证卡的状态
                classRoom.setState(1);
                classRoomService.updateById(classRoom);
            }
        }

        if(StringUtils.isNotEmpty(id)){
            //更新
        }else {
            //保存
            service.save(entity);
        }
        PrintWriter writer = resp.getWriter();
        writer.write("ok");
        writer.flush();
    }

    @Override
    public void remove(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }

    @Override
    public void findById(HttpServletRequest req, HttpServletResponse resp) throws Exception {

    }
}
