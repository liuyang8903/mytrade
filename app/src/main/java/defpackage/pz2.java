package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import net.metaquotes.channels.DownloadDispatcher;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.Publisher;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class pz2 {
    private final List a = new ArrayList();
    private final gg1 b;
    private final s51 c;

    public pz2(gg1 gg1Var, s51 s51Var) {
        this.b = gg1Var;
        this.c = s51Var;
    }

    private void e(long j) {
        ((DownloadDispatcher) this.c.get()).d();
        Publisher.publish(1020, 17, 0, Long.valueOf(j));
    }

    public void a(Object obj, Bitmap bitmap) {
        if (obj == null || bitmap == null) {
            return;
        }
        this.b.b(String.valueOf(obj), bitmap);
    }

    public void b() {
        this.b.c();
    }

    public BitmapDrawable c(Object obj) {
        if (obj == null) {
            return null;
        }
        return this.b.f(String.valueOf(obj));
    }

    public ListIterator d() {
        ListIterator listIterator;
        synchronized (this.a) {
            listIterator = this.a.listIterator();
        }
        return listIterator;
    }

    public void f(MessageAttachment messageAttachment) {
        if (messageAttachment == null) {
            return;
        }
        synchronized (this.a) {
            try {
                if (messageAttachment.isImage()) {
                    this.a.remove(messageAttachment);
                    this.b.d(messageAttachment.getId());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void g(MessageAttachment messageAttachment) {
        if (messageAttachment == null) {
            return;
        }
        synchronized (this.a) {
            try {
                if (messageAttachment.isImage()) {
                    this.a.add(messageAttachment);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        e(messageAttachment.getId());
    }
}
