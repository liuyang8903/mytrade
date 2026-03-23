package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import net.metaquotes.metatrader4.network.BrokerInfo;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ah {
    private final Context c;
    private final Map a = new HashMap();
    private final ExecutorService b = Executors.newSingleThreadExecutor();
    private Future d = null;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements e52 {
        final /* synthetic */ e52 a;

        a(e52 e52Var) {
            this.a = e52Var;
        }

        @Override // defpackage.e52
        public void b(Exception exc) {
            this.a.b(exc);
        }

        @Override // defpackage.e52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            ah.this.e(list);
            this.a.a(list);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements e52 {
        final /* synthetic */ e52 a;

        b(e52 e52Var) {
            this.a = e52Var;
        }

        @Override // defpackage.e52
        public void b(Exception exc) {
            this.a.b(exc);
        }

        @Override // defpackage.e52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            BrokerInfo brokerInfo;
            if (list != null) {
                ah.this.e(list);
                if (!list.isEmpty()) {
                    brokerInfo = (BrokerInfo) list.get(0);
                    this.a.a(brokerInfo);
                }
            }
            brokerInfo = null;
            this.a.a(brokerInfo);
        }
    }

    public ah(Context context) {
        this.c = context;
    }

    private Future b(Callable callable, e52 e52Var) {
        return this.b.submit(new v8(callable, e52Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(List list) {
        synchronized (this.a) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    BrokerInfo brokerInfo = (BrokerInfo) it.next();
                    this.a.put(brokerInfo.getCompany(), brokerInfo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(String str, e52 e52Var) {
        BrokerInfo brokerInfo;
        if (e52Var == null) {
            return;
        }
        synchronized (this.a) {
            brokerInfo = (BrokerInfo) this.a.get(str);
        }
        if (brokerInfo != null) {
            e52Var.a(brokerInfo);
        }
        b(new x92(this.c, str), new b(e52Var));
    }

    public void d(String str, e52 e52Var) {
        if (e52Var == null) {
            return;
        }
        if (str == null || str.isEmpty()) {
            e52Var.a(new ArrayList());
            return;
        }
        Future future = this.d;
        if (future != null) {
            future.cancel(true);
        }
        this.d = b(new x92(this.c, str), new a(e52Var));
    }
}
