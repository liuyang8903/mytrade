package net.metaquotes.metatrader4.network;

import android.text.TextUtils;
import defpackage.gh;
import defpackage.j10;
import defpackage.v11;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class a {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: net.metaquotes.metatrader4.network.a$a, reason: collision with other inner class name */
    public static final class C0136a {
        private final List a;
        private final Map b;

        public C0136a(List list, Map map) {
            v11.e(list, "brokers");
            v11.e(map, "migrations");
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
            if (!(obj instanceof C0136a)) {
                return false;
            }
            C0136a c0136a = (C0136a) obj;
            return v11.a(this.a, c0136a.a) && v11.a(this.b, c0136a.b);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            return "Result(brokers=" + this.a + ", migrations=" + this.b + ")";
        }
    }

    public final List a(List list) {
        v11.e(list, "brokers");
        return j10.o0(j10.t0(list));
    }

    public final C0136a b(List list) {
        String str;
        String str2;
        v11.e(list, "brokers");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        ListIterator listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            BrokerInfo brokerInfo = (BrokerInfo) listIterator.next();
            String company = brokerInfo.getCompany();
            List<gh> servers = brokerInfo.getServers();
            if (!TextUtils.isEmpty(company) && servers != null && !servers.isEmpty()) {
                ListIterator<gh> listIterator2 = servers.listIterator();
                while (listIterator2.hasNext()) {
                    gh next = listIterator2.next();
                    gh g = next.g();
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
                            v11.d(brokerInfo3, "redirect");
                            listIterator.set(brokerInfo3);
                        }
                    }
                    if (g != null && str != null && str2 != null) {
                        linkedHashMap.put(str, str2);
                    }
                }
            }
        }
        return new C0136a(arrayList, linkedHashMap);
    }
}
