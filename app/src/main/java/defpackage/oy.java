package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import net.metaquotes.channels.f;
import net.metaquotes.channels.h;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class oy extends bt0 {
    private final f a;
    private final Handler b;

    public oy(f fVar) {
        v11.e(fVar, "authManager");
        this.a = fVar;
        this.b = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(ly lyVar, h hVar) {
        lyVar.a().a(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(ly lyVar, IOException iOException) {
        lyVar.a().b(iOException);
    }

    @Override // defpackage.bt0
    protected Class c() {
        return ly.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.bt0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(final ly lyVar) {
        v11.e(lyVar, "command");
        try {
            final h n = this.a.n(lyVar.c(), lyVar.b());
            this.b.post(new Runnable() { // from class: my
                @Override // java.lang.Runnable
                public final void run() {
                    oy.h(ly.this, n);
                }
            });
        } catch (IOException e) {
            this.b.post(new Runnable() { // from class: ny
                @Override // java.lang.Runnable
                public final void run() {
                    oy.i(ly.this, e);
                }
            });
        }
    }
}
