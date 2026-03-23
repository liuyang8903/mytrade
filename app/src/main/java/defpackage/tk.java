package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class tk extends ww1 implements m41 {
    public static final tk c = new tk();

    private tk() {
        super(ph.p(uk.a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.f
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public int e(char[] cArr) {
        v11.e(cArr, "<this>");
        return cArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ww1
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void f(m40 m40Var, char[] cArr, int i) {
        v11.e(m40Var, "encoder");
        v11.e(cArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            m40Var.o(a(), i2, cArr[i2]);
        }
    }
}
