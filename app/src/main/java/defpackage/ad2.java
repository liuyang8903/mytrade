package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.metaquotes.metatrader4.network.BrokerInfo;
import net.metaquotes.metatrader4.types.ServerRecord;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ad2 extends tx2 {
    private final ah n;
    private Runnable o = null;
    private final Handler p = new Handler(Looper.getMainLooper());
    private final gi1 q = new gi1();
    private final gi1 r = new gi1();
    private final gi1 s = new gi1(Boolean.FALSE);
    private boolean t;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements e52 {
        final /* synthetic */ String a;

        a(String str) {
            this.a = str;
        }

        @Override // defpackage.e52
        public void b(Exception exc) {
            ad2.this.s.q(Boolean.FALSE);
        }

        @Override // defpackage.e52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            gi1 gi1Var = ad2.this.q;
            ad2 ad2Var = ad2.this;
            gi1Var.q(ad2Var.u(list, ad2Var.t, ad2.this.x(this.a)));
            ad2.this.s.q(Boolean.FALSE);
        }
    }

    public ad2(ah ahVar) {
        this.n = ahVar;
    }

    private void B(String str) {
        this.n.d(str, new a(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List u(List list, boolean z, boolean z2) {
        net.metaquotes.metatrader4.terminal.a r0;
        ServerRecord serversFind;
        List<gh> servers;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BrokerInfo brokerInfo = (BrokerInfo) it.next();
            if (!brokerInfo.limitedAccess && (servers = brokerInfo.getServers()) != null) {
                for (gh ghVar : servers) {
                    if (!ghVar.g && ghVar.g() == null) {
                        arrayList.add(new hh(ghVar, brokerInfo.getCompany(), brokerInfo.website, brokerInfo.logoHash));
                    }
                }
            }
        }
        if (z2 && (r0 = net.metaquotes.metatrader4.terminal.a.r0()) != null && (serversFind = r0.serversFind("MQDev-Pokemon")) != null) {
            arrayList.add(new hh(new gh("MQDev-Pokemon", Collections.singletonList("192.168.6.171:449"), 1, "100", "forex,USD", 10000, false, null), serversFind.m, serversFind.s, serversFind.o));
        }
        if (!z) {
            return new ArrayList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hh hhVar = (hh) obj;
            if (w(hhVar.e())) {
                arrayList2.add(hhVar);
            }
        }
        return arrayList2;
    }

    private boolean w(gh ghVar) {
        String d = ghVar.d();
        return (ghVar.c() == 0 || d == null || d.isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean x(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return lowerCase.equalsIgnoreCase("MQDev-Pokemon") || lowerCase.equalsIgnoreCase("MQDev");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(String str) {
        this.s.q(Boolean.TRUE);
        B(str);
    }

    public void A() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        r0.A("", arrayList, false);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ServerRecord serverRecord = (ServerRecord) obj;
            if (!serverRecord.a()) {
                arrayList2.add(new jb0(serverRecord.m, serverRecord.n, serverRecord.s, serverRecord.o));
            }
        }
        arrayList2.add(new td0("", "", "", ""));
        this.q.q(arrayList2);
    }

    public void C(boolean z) {
        this.t = z;
    }

    public void D(final String str) {
        if ((str == null ? "" : str).equals(this.r.f())) {
            return;
        }
        this.r.q(str);
        Runnable runnable = this.o;
        if (runnable != null) {
            this.p.removeCallbacks(runnable);
        }
        if (!v(str)) {
            A();
            return;
        }
        Runnable runnable2 = new Runnable() { // from class: zc2
            @Override // java.lang.Runnable
            public final void run() {
                ad2.this.z(str);
            }
        };
        this.o = runnable2;
        this.p.postDelayed(runnable2, 300L);
    }

    public q t() {
        return this.q;
    }

    public boolean v(String str) {
        return str != null && str.length() >= 3;
    }

    public q y() {
        return this.s;
    }
}
