package defpackage;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import net.metaquotes.metatrader4.network.BrokerInfo;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class xf1 {
    public final String a(List list) {
        k61.e(list, "brokers");
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BrokerInfo brokerInfo = (BrokerInfo) it.next();
            for (qh qhVar : brokerInfo.getServers()) {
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
                sb.append("limitedAccess=" + (qhVar.h() ? 1 : 0) + "\n");
                sb.append("server=" + qhVar.f() + "\n");
                sb.append("access=" + TextUtils.join(",", qhVar.a()) + "\n");
                sb.append("flags=" + qhVar.c() + "\n");
                String e = qhVar.e();
                if (e == null) {
                    e = "";
                }
                sb.append("leverage=" + e + "\n");
                String d = qhVar.d();
                if (d == null) {
                    d = "";
                }
                sb.append("group=" + d + "\n");
                if (qhVar.b() != 0) {
                    obj = Integer.valueOf(qhVar.b());
                }
                sb.append("deposit=" + obj + "\n");
            }
        }
        String sb2 = sb.toString();
        k61.d(sb2, "toString(...)");
        return sb2;
    }
}
