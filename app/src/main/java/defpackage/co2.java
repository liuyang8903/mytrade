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

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class co2 extends lb3 {
    private final ih b;
    private Runnable c = null;
    private final Handler d = new Handler(Looper.getMainLooper());
    private final ho1 e = new ho1();
    private final ho1 f = new ho1();
    private final ho1 g = new ho1(Boolean.FALSE);
    private boolean h;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements ze2 {
        final /* synthetic */ String a;

        a(String str) {
            this.a = str;
        }

        @Override // defpackage.ze2
        public void b(Exception exc) {
            co2.this.g.q(Boolean.FALSE);
        }

        @Override // defpackage.ze2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            ho1 ho1Var = co2.this.e;
            co2 co2Var = co2.this;
            ho1Var.q(co2Var.n(list, co2Var.h, co2.this.q(this.a)));
            co2.this.g.q(Boolean.FALSE);
        }
    }

    public co2(ih ihVar) {
        this.b = ihVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List n(List list, boolean z, boolean z2) {
        net.metaquotes.metatrader4.terminal.a r0;
        ServerRecord serversFind;
        List<qh> servers;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BrokerInfo brokerInfo = (BrokerInfo) it.next();
            if (!brokerInfo.limitedAccess && (servers = brokerInfo.getServers()) != null) {
                for (qh qhVar : servers) {
                    if (!qhVar.g && qhVar.g() == null) {
                        arrayList.add(new rh(qhVar, brokerInfo.getCompany(), brokerInfo.website, brokerInfo.logoHash));
                    }
                }
            }
        }
        if (z2 && (r0 = net.metaquotes.metatrader4.terminal.a.r0()) != null && (serversFind = r0.serversFind("MQDev-Pokemon")) != null) {
            arrayList.add(new rh(new qh("MQDev-Pokemon", Collections.singletonList("192.168.6.171:449"), 1, "100", "forex,USD", 10000, false, null), serversFind.m, serversFind.s, serversFind.o));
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
            rh rhVar = (rh) obj;
            if (p(rhVar.e())) {
                arrayList2.add(rhVar);
            }
        }
        return arrayList2;
    }

    private boolean p(qh qhVar) {
        String d = qhVar.d();
        return (qhVar.c() == 0 || d == null || d.isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return lowerCase.equalsIgnoreCase("MQDev-Pokemon") || lowerCase.equalsIgnoreCase("MQDev");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(String str) {
        this.g.q(Boolean.TRUE);
        u(str);
    }

    private void u(String str) {
        this.b.d(str, new a(str));
    }

    public q m() {
        return this.e;
    }

    public boolean o(String str) {
        return str != null && str.length() >= 3;
    }

    public q r() {
        return this.g;
    }

    public void t() {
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
                arrayList2.add(new hd0(serverRecord.m, serverRecord.n, serverRecord.s, serverRecord.o));
            }
        }
        arrayList2.add(new wf0("", "", "", ""));
        this.e.q(arrayList2);
    }

    public void v(boolean z) {
        this.h = z;
    }

    public void w(final String str) {
        if ((str == null ? "" : str).equals(this.f.f())) {
            return;
        }
        this.f.q(str);
        Runnable runnable = this.c;
        if (runnable != null) {
            this.d.removeCallbacks(runnable);
        }
        if (!o(str)) {
            t();
            return;
        }
        Runnable runnable2 = new Runnable() { // from class: bo2
            @Override // java.lang.Runnable
            public final void run() {
                co2.this.s(str);
            }
        };
        this.c = runnable2;
        this.d.postDelayed(runnable2, 300L);
    }
}
