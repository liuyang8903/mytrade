package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import defpackage.rr1;
import java.util.ArrayList;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.AccountRecord;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class j93 {
    public static final a c = new a(null);
    private final jg2 a;
    private final h02 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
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
                    if (accountRecord != null && (str3 = accountRecord.o) != null && k61.a(str3, str) && ((j == -1 && accountRecord.s) || accountRecord.n == j)) {
                        return accountRecord;
                    }
                }
                int size2 = arrayList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    AccountRecord accountRecord2 = arrayList.get(i2);
                    if (accountRecord2 != null && (str2 = accountRecord2.o) != null && k61.a(str2, str) && (j == -1 || accountRecord2.n == j)) {
                        return accountRecord2;
                    }
                }
            }
            return null;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends u80 {
        int A;
        Object m;
        Object n;
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        Object t;
        Object u;
        Object v;
        Object w;
        long x;
        /* synthetic */ Object y;

        b(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.y = obj;
            this.A |= Integer.MIN_VALUE;
            return j93.this.b(null, this);
        }
    }

    public j93(jg2 jg2Var, h02 h02Var) {
        k61.e(jg2Var, "_mRouter");
        k61.e(h02Var, "orderUseCase");
        this.a = jg2Var;
        this.b = h02Var;
    }

    public static final AccountRecord c(net.metaquotes.metatrader4.terminal.a aVar, String str, long j) {
        return c.a(aVar, str, j);
    }

    public final void a(i93 i93Var) {
        k61.e(i93Var, "params");
        Bundle bundle = new Bundle();
        String str = i93Var.e;
        if (str != null) {
            bundle.putString("symbols", str);
        }
        String str2 = i93Var.f;
        if (str2 != null) {
            bundle.putString("period", str2);
        }
        if (ml1.j()) {
            d("trade", bundle);
        }
        if (k61.a("trade", i93Var.d) && !TextUtils.isEmpty(i93Var.e)) {
            i93Var.d = "order";
        }
        d(i93Var.d, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01fa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(android.net.Uri r20, defpackage.s80 r21) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j93.b(android.net.Uri, s80):java.lang.Object");
    }

    public final void d(String str, Bundle bundle) {
        rr1 a2 = rr1.a.l(new rr1.a(), 0, true, false, 4, null).a();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        int i = R.id.content;
        if (str == null || r0 == null) {
            this.a.b(R.id.content, R.id.nav_quotes, bundle, a2);
            return;
        }
        if (ml1.j()) {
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
            if (ml1.j()) {
                i = R.id.content_right;
            }
            this.a.d(i, R.id.nav_chart, bundle);
            return;
        }
        this.a.b(R.id.content, R.id.nav_quotes, bundle, a2);
    }
}
