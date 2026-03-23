package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import defpackage.jl1;
import java.util.ArrayList;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.AccountRecord;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class tv2 {
    public static final a c = new a(null);
    private final e62 a;
    private final hs1 b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final AccountRecord a(net.metaquotes.metatrader4.terminal.a aVar, String str, long j) {
            String str2;
            String str3;
            if (aVar != null && str != null) {
                ArrayList arrayList = new ArrayList();
                aVar.accountsGet(arrayList);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    AccountRecord accountRecord = arrayList.get(i);
                    if (accountRecord != null && (str3 = accountRecord.o) != null && v11.a(str3, str) && ((j == -1 && accountRecord.s) || accountRecord.n == j)) {
                        return accountRecord;
                    }
                }
                int size2 = arrayList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    AccountRecord accountRecord2 = arrayList.get(i2);
                    if (accountRecord2 != null && (str2 = accountRecord2.o) != null && v11.a(str2, str) && (j == -1 || accountRecord2.n == j)) {
                        return accountRecord2;
                    }
                }
            }
            return null;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends p70 {
        long A;
        /* synthetic */ Object B;
        int D;
        Object p;
        Object q;
        Object r;
        Object s;
        Object t;
        Object u;
        Object v;
        Object w;
        Object x;
        Object y;
        Object z;

        b(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.B = obj;
            this.D |= Integer.MIN_VALUE;
            return tv2.this.b(null, this);
        }
    }

    public tv2(e62 e62Var, hs1 hs1Var) {
        v11.e(e62Var, "_mRouter");
        v11.e(hs1Var, "orderUseCase");
        this.a = e62Var;
        this.b = hs1Var;
    }

    public static final AccountRecord c(net.metaquotes.metatrader4.terminal.a aVar, String str, long j) {
        return c.a(aVar, str, j);
    }

    public final void a(sv2 sv2Var) {
        v11.e(sv2Var, "params");
        Bundle bundle = new Bundle();
        String str = sv2Var.e;
        if (str != null) {
            bundle.putString("symbols", str);
        }
        String str2 = sv2Var.f;
        if (str2 != null) {
            bundle.putString("period", str2);
        }
        if (of1.j()) {
            d("trade", bundle);
        }
        if (v11.a("trade", sv2Var.d) && !TextUtils.isEmpty(sv2Var.e)) {
            sv2Var.d = "order";
        }
        d(sv2Var.d, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(android.net.Uri r20, defpackage.n70 r21) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tv2.b(android.net.Uri, n70):java.lang.Object");
    }

    public final void d(String str, Bundle bundle) {
        jl1 a2 = jl1.a.l(new jl1.a(), 0, true, false, 4, null).a();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        int i = R.id.content;
        if (str == null || r0 == null) {
            this.a.b(R.id.content, R.id.nav_quotes, bundle, a2);
            return;
        }
        if (of1.j()) {
            this.a.l();
        }
        int hashCode = str.hashCode();
        if (hashCode != 94623710) {
            if (hashCode != 106006350) {
                if (hashCode == 110621028 && str.equals("trade")) {
                    this.a.b(R.id.content, R.id.nav_trade, bundle, a2);
                    return;
                }
            } else if (str.equals("order")) {
                String string = bundle != null ? bundle.getString("symbols") : null;
                MQString mQString = new MQString();
                if (string != null) {
                    mQString.a(string);
                }
                if (r0.selectedIsTradable(mQString)) {
                    this.b.g(string);
                } else {
                    this.a.b(R.id.content, R.id.nav_trade, bundle, a2);
                }
                mQString.e();
                return;
            }
        } else if (str.equals("chart")) {
            if (of1.j()) {
                i = R.id.content_right;
            }
            this.a.d(i, R.id.nav_chart, bundle);
            return;
        }
        this.a.b(R.id.content, R.id.nav_quotes, bundle, a2);
    }
}
