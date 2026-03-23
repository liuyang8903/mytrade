package defpackage;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import net.metaquotes.metatrader4.network.BrokerInfo;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class va1 {
    public final String a(List list) {
        v11.e(list, "brokers");
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BrokerInfo brokerInfo = (BrokerInfo) it.next();
            for (gh ghVar : brokerInfo.getServers()) {
                sb.append("company=" + brokerInfo.getCompany() + "\n");
                String str = brokerInfo.website;
                Object obj = "";
                if (str == null) {
                    str = "";
                }
                sb.append("website=" + str + "\n");
                String str2 = brokerInfo.logoHash;
                if (str2 == null) {
                    str2 = "";
                }
                sb.append("logo=" + str2 + "\n");
                sb.append("limitedAccess=" + (ghVar.h() ? 1 : 0) + "\n");
                sb.append("server=" + ghVar.f() + "\n");
                sb.append("access=" + TextUtils.join(",", ghVar.a()) + "\n");
                sb.append("flags=" + ghVar.c() + "\n");
                String e = ghVar.e();
                if (e == null) {
                    e = "";
                }
                sb.append("leverage=" + e + "\n");
                String d = ghVar.d();
                if (d == null) {
                    d = "";
                }
                sb.append("group=" + d + "\n");
                if (ghVar.b() != 0) {
                    obj = Integer.valueOf(ghVar.b());
                }
                sb.append("deposit=" + obj + "\n");
            }
        }
        String sb2 = sb.toString();
        v11.d(sb2, "toString(...)");
        return sb2;
    }
}
