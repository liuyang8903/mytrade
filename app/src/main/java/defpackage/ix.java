package defpackage;

import defpackage.f12;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.ConnectionState;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ix extends f12 {
    private final jx b;
    private final m13 c;
    private final long d;

    public ix(jx jxVar, m13 m13Var, long j) {
        this.b = jxVar;
        this.c = m13Var;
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
                if (!qg1.b()) {
                    Thread.sleep(j * 1000);
                }
            } catch (InterruptedException unused) {
            }
            i++;
        }
        return ConnectionState.getState() == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(f12.a aVar, final s80 s80Var) {
        boolean z = aVar.a() == null;
        boolean z2 = aVar instanceof f12.a.C0090a;
        boolean z3 = aVar instanceof f12.a.c;
        int b = aVar.b();
        if (z) {
            List d = this.b.d(this.d, b);
            if (d.isEmpty()) {
                this.b.b(this.d, -1L, new e21() { // from class: fx
                    @Override // defpackage.e21
                    public final void a(Object obj) {
                        List list = (List) obj;
                        s80.this.resumeWith(new f12.b.a(list, -2L, !r5.isEmpty() ? Long.valueOf(((n11) list.get(list.size() - 1)).getId()) : null));
                    }
                });
                return;
            } else {
                s80Var.resumeWith(new f12.b.a(d, Long.valueOf(((n11) d.get(0)).getId()), Long.valueOf(((n11) d.get(d.size() - 1)).getId())));
                return;
            }
        }
        if (!z3) {
            if (z2) {
                this.b.c(this.d, ((Long) aVar.a()).longValue(), b, new e21() { // from class: hx
                    @Override // defpackage.e21
                    public final void a(Object obj) {
                        List list = (List) obj;
                        s80.this.resumeWith(new f12.b.a(list, null, !r5.isEmpty() ? Long.valueOf(((n11) list.get(list.size() - 1)).getId()) : null));
                    }
                });
                return;
            } else {
                if (((Long) aVar.a()).longValue() == -10) {
                    List e = this.b.e(this.d);
                    s80Var.resumeWith(new f12.b.a(e, null, !e.isEmpty() ? Long.valueOf(((n11) e.get(e.size() - 1)).getId()) : null));
                    return;
                }
                return;
            }
        }
        if (aVar.a() != null && ((Long) aVar.a()).longValue() == -2) {
            s80Var.resumeWith(new f12.b.a(new ArrayList(), null, null));
        } else if (m()) {
            this.b.b(this.d, aVar.a() != null ? ((Long) aVar.a()).longValue() : -1L, new e21() { // from class: gx
                @Override // defpackage.e21
                public final void a(Object obj) {
                    s80.this.resumeWith(new f12.b.a((List) obj, null, null));
                }
            });
        } else {
            s80Var.resumeWith(new f12.b.a(new ArrayList(), null, null));
        }
    }

    @Override // defpackage.f12
    public Object f(final f12.a aVar, final s80 s80Var) {
        this.c.execute(new Runnable() { // from class: ex
            @Override // java.lang.Runnable
            public final void run() {
                ix.this.o(aVar, s80Var);
            }
        });
        return l61.e();
    }

    @Override // defpackage.f12
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Long d(g12 g12Var) {
        return -10L;
    }
}
