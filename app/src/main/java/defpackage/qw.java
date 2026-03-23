package defpackage;

import defpackage.ft1;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.ConnectionState;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class qw extends ft1 {
    private final rw b;
    private final dp2 c;
    private final long d;

    public qw(rw rwVar, dp2 dp2Var, long j) {
        this.b = rwVar;
        this.c = dp2Var;
        this.d = j;
    }

    private boolean m() {
        int i = 1;
        while (ConnectionState.getState() != 3) {
            long j = i;
            if (j > 5) {
                break;
            }
            try {
                if (!ob1.b()) {
                    Thread.sleep(j * 1000);
                }
            } catch (InterruptedException unused) {
            }
            i++;
        }
        return ConnectionState.getState() == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(ft1.a aVar, final n70 n70Var) {
        boolean z = aVar.a() == null;
        boolean z2 = aVar instanceof ft1.a.C0098a;
        boolean z3 = aVar instanceof ft1.a.c;
        int b = aVar.b();
        if (z) {
            List d = this.b.d(this.d, b);
            if (d.isEmpty()) {
                this.b.b(this.d, -1L, new sx0() { // from class: nw
                    @Override // defpackage.sx0
                    public final void a(Object obj) {
                        List list = (List) obj;
                        n70.this.i(new ft1.b.a(list, -2L, !r5.isEmpty() ? Long.valueOf(((bx0) list.get(list.size() - 1)).getId()) : null));
                    }
                });
                return;
            } else {
                n70Var.i(new ft1.b.a(d, Long.valueOf(((bx0) d.get(0)).getId()), Long.valueOf(((bx0) d.get(d.size() - 1)).getId())));
                return;
            }
        }
        if (!z3) {
            if (z2) {
                this.b.c(this.d, ((Long) aVar.a()).longValue(), b, new sx0() { // from class: pw
                    @Override // defpackage.sx0
                    public final void a(Object obj) {
                        List list = (List) obj;
                        n70.this.i(new ft1.b.a(list, null, !r5.isEmpty() ? Long.valueOf(((bx0) list.get(list.size() - 1)).getId()) : null));
                    }
                });
                return;
            } else {
                if (((Long) aVar.a()).longValue() == -10) {
                    List e = this.b.e(this.d);
                    n70Var.i(new ft1.b.a(e, null, !e.isEmpty() ? Long.valueOf(((bx0) e.get(e.size() - 1)).getId()) : null));
                    return;
                }
                return;
            }
        }
        if (aVar.a() != null && ((Long) aVar.a()).longValue() == -2) {
            n70Var.i(new ft1.b.a(new ArrayList(), null, null));
        } else if (m()) {
            this.b.b(this.d, aVar.a() != null ? ((Long) aVar.a()).longValue() : -1L, new sx0() { // from class: ow
                @Override // defpackage.sx0
                public final void a(Object obj) {
                    n70.this.i(new ft1.b.a((List) obj, null, null));
                }
            });
        } else {
            n70Var.i(new ft1.b.a(new ArrayList(), null, null));
        }
    }

    @Override // defpackage.ft1
    public Object f(final ft1.a aVar, final n70 n70Var) {
        this.c.execute(new Runnable() { // from class: mw
            @Override // java.lang.Runnable
            public final void run() {
                qw.this.o(aVar, n70Var);
            }
        });
        return w11.c();
    }

    @Override // defpackage.ft1
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Long d(gt1 gt1Var) {
        return -10L;
    }
}
