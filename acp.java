import java.util.ArrayList;

class MemberInfo {
    private String name;
    private int gradYear;
    private boolean goodStanding;

    public MemberInfo(String name, int gradYear, boolean goodStanding) {
        this.name = name;
        this.gradYear = gradYear;
        this.goodStanding = goodStanding;
    }

    public int getGradYear() {
        return gradYear;
    }

    public boolean inGoodStanding() {
        return goodStanding;
    }

    public String getName() {
        return name;
    }
}

public class acp {
    private ArrayList<MemberInfo> memberList;

    public acp() {
        memberList = new ArrayList<MemberInfo>();
    }

    // Part (a)
    public void addMembers(String[] names, int gradYear) {
        for (String name : names) {
            memberList.add(new MemberInfo(name, gradYear, true));
        }
    }

    // Part (b)
    public ArrayList<MemberInfo> removeMembers(int year) {
        ArrayList<MemberInfo> result = new ArrayList<MemberInfo>();

        for (int i = memberList.size() - 1; i >= 0; i--) {
            MemberInfo member = memberList.get(i);

            if (member.getGradYear() <= year) {
                if (member.inGoodStanding()) {
                    result.add(member);
                }
                memberList.remove(i);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        acp club = new acp();

        String[] names = {
            "SMITH, JANE",
            "FOX, STEVE",
            "XIN, MICHAEL",
            "GARCIA, MARIA"
        };

        club.addMembers(names, 2018);

        ArrayList<MemberInfo> graduated = club.removeMembers(2018);

        System.out.println("Graduated Members:");

        for (MemberInfo member : graduated) {
            System.out.println(member.getName());
        }
    }
}