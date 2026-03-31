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

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ih {
    private final Context c;
    private final Map a = new HashMap();
    private final ExecutorService b = Executors.newSingleThreadExecutor();
    private Future d = null;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements ze2 {
        final /* synthetic */ ze2 a;

        a(ze2 ze2Var) {
            this.a = ze2Var;
        }

        @Override // defpackage.ze2
        public void b(Exception exc) {
            this.a.b(exc);
        }

        @Override // defpackage.ze2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            ih.this.e(list);
            this.a.a(list);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements ze2 {
        final /* synthetic */ ze2 a;

        b(ze2 ze2Var) {
            this.a = ze2Var;
        }

        @Override // defpackage.ze2
        public void b(Exception exc) {
            this.a.b(exc);
        }

        @Override // defpackage.ze2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            BrokerInfo brokerInfo;
            if (list != null) {
                ih.this.e(list);
                if (!list.isEmpty()) {
                    brokerInfo = (BrokerInfo) list.get(0);
                    this.a.a(brokerInfo);
                }
            }
            brokerInfo = null;
            this.a.a(brokerInfo);
        }
    }

    public ih(Context context) {
        this.c = context;
    }

    private Future b(Callable callable, ze2 ze2Var) {
        return this.b.submit(new s8(callable, ze2Var));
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

    public void c(String str, ze2 ze2Var) {
        BrokerInfo brokerInfo;
        if (ze2Var == null) {
            return;
        }
        synchronized (this.a) {
            brokerInfo = (BrokerInfo) this.a.get(str);
        }
        if (brokerInfo != null) {
            ze2Var.a(brokerInfo);
        }
        b(new tk2(this.c, str), new b(ze2Var));
    }

    public void d(String str, ze2 ze2Var) {
        if (ze2Var == null) {
            return;
        }
        if (str == null || str.isEmpty()) {
            ze2Var.a(new ArrayList());
            return;
        }
        Future future = this.d;
        if (future != null) {
            future.cancel(true);
        }
        this.d = b(new tk2(this.c, str), new a(ze2Var));
    }
}
