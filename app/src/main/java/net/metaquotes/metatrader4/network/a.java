package net.metaquotes.metatrader4.network;

import android.text.TextUtils;
import defpackage.j20;
import defpackage.k61;
import defpackage.qh;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class a {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: net.metaquotes.metatrader4.network.a$a, reason: collision with other inner class name */
    public static final class C0126a {
        private final List a;
        private final Map b;

        public C0126a(List list, Map map) {
            k61.e(list, "brokers");
            k61.e(map, "migrations");
            this.a = list;
            this.b = map;
        }

        public final List a() {
            return this.a;
        }

        public final Map b() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0126a)) {
                return false;
            }
            C0126a c0126a = (C0126a) obj;
            return k61.a(this.a, c0126a.a) && k61.a(this.b, c0126a.b);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            return "Result(brokers=" + this.a + ", migrations=" + this.b + ")";
        }
    }

    public final List a(List list) {
        k61.e(list, "brokers");
        return j20.v0(j20.A0(list));
    }

    public final C0126a b(List list) {
        String str;
        String str2;
        k61.e(list, "brokers");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        ListIterator listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            BrokerInfo brokerInfo = (BrokerInfo) listIterator.next();
            String company = brokerInfo.getCompany();
            List<qh> servers = brokerInfo.getServers();
            if (!TextUtils.isEmpty(company) && servers != null && !servers.isEmpty()) {
                ListIterator<qh> listIterator2 = servers.listIterator();
                while (listIterator2.hasNext()) {
                    qh next = listIterator2.next();
                    qh g = next.g();
                    if (g == null || TextUtils.isEmpty(g.f()) || g.a().isEmpty()) {
                        str = null;
                        str2 = null;
                    } else {
                        str = next.f();
                        str2 = g.f();
                        listIterator2.set(g);
                        BrokerInfo brokerInfo2 = brokerInfo.redirect;
                        if (brokerInfo2 != null && !TextUtils.isEmpty(brokerInfo2.getCompany())) {
                            brokerInfo.redirect.getServers().addAll(servers);
                            BrokerInfo brokerInfo3 = brokerInfo.redirect;
                            k61.d(brokerInfo3, "redirect");
                            listIterator.set(brokerInfo3);
                        }
                    }
                    if (g != null && str != null && str2 != null) {
                        linkedHashMap.put(str, str2);
                    }
                }
            }
        }
        return new C0126a(arrayList, linkedHashMap);
    }
}
