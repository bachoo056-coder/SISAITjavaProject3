package chap3.p7;

public class DmbCellPhoneExample {
    public static void main(String[] args) {
        DmCellPhone dmCellPhone = new DmCellPhone("자바폰", "검정", 10);

        System.out.println("model : "+dmCellPhone.model);
        System.out.println("color : "+dmCellPhone.channel);
        System.out.println("channel : "+dmCellPhone.channel);

        dmCellPhone.powerOn();
        dmCellPhone.bell();
        dmCellPhone.sendVoice("여보세요?");
        dmCellPhone.receiveVoice("안녕하세요. 홍길동입니다");
        dmCellPhone.sendVoice("네, 반갑습니다");
        dmCellPhone.hangUp();

        dmCellPhone.turnOnDmb();
        dmCellPhone.changeChannelDmb(12);
        dmCellPhone.turnOffDmb();
    }
}
