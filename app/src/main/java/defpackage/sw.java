package defpackage;

import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class sw implements rw {
    private final d2 a;
    private final kw b;
    private int c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements f52 {
        final /* synthetic */ sx0 a;

        a(sx0 sx0Var) {
            this.a = sx0Var;
        }

        @Override // defpackage.f52
        public void b(Exception exc) {
            sx0 sx0Var = this.a;
            if (sx0Var != null) {
                sx0Var.a(new ArrayList());
            }
        }

        @Override // defpackage.f52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            sw.this.c += list.size();
            sx0 sx0Var = this.a;
            if (sx0Var != null) {
                sx0Var.a(list);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements f52 {
        final /* synthetic */ sx0 a;

        b(sx0 sx0Var) {
            this.a = sx0Var;
        }

        @Override // defpackage.f52
        public void b(Exception exc) {
            sx0 sx0Var = this.a;
            if (sx0Var != null) {
                sx0Var.a(new ArrayList());
            }
        }

        @Override // defpackage.f52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(List list) {
            sw.this.c += list.size();
            sx0 sx0Var = this.a;
            if (sx0Var != null) {
                sx0Var.a(list);
            }
        }
    }

    public sw(d2 d2Var, kw kwVar) {
        this.a = d2Var;
        this.b = kwVar;
    }

    @Override // defpackage.rw
    public lr0 a(long j) {
        return this.b.a(j);
    }

    @Override // defpackage.rw
    public void b(long j, long j2, sx0 sx0Var) {
        this.a.J0(j, j2, new b(sx0Var));
    }

    @Override // defpackage.rw
    public void c(long j, long j2, int i, sx0 sx0Var) {
        this.a.G0(j, j2, i, new a(sx0Var));
    }

    @Override // defpackage.rw
    public List d(long j, int i) {
        List l0 = this.a.l0(j, i);
        this.c += l0.size();
        return l0;
    }

    @Override // defpackage.rw
    public List e(long j) {
        return this.a.l0(j, Math.max(this.c, 30));
    }
}
