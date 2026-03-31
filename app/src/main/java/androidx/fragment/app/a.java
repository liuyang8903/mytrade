package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q;
import java.io.PrintWriter;
import java.util.ArrayList;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class a extends q implements FragmentManager.l {
    final FragmentManager t;
    boolean u;
    int v;
    boolean w;

    a(FragmentManager fragmentManager) {
        super(fragmentManager.t0(), fragmentManager.w0() != null ? fragmentManager.w0().h().getClassLoader() : null);
        this.v = -1;
        this.w = false;
        this.t = fragmentManager;
    }

    public String A() {
        return this.k;
    }

    public void B() {
        if (this.s != null) {
            for (int i = 0; i < this.s.size(); i++) {
                ((Runnable) this.s.get(i)).run();
            }
            this.s = null;
        }
    }

    Fragment C(ArrayList arrayList, Fragment fragment) {
        for (int size = this.c.size() - 1; size >= 0; size--) {
            q.a aVar = (q.a) this.c.get(size);
            int i = aVar.a;
            if (i != 1) {
                if (i != 3) {
                    switch (i) {
                        case 8:
                            fragment = null;
                            break;
                        case 9:
                            fragment = aVar.b;
                            break;
                        case 10:
                            aVar.i = aVar.h;
                            break;
                    }
                }
                arrayList.add(aVar.b);
            }
            arrayList.remove(aVar.b);
        }
        return fragment;
    }

    @Override // androidx.fragment.app.FragmentManager.l
    public boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (FragmentManager.J0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.i) {
            return true;
        }
        this.t.g(this);
        return true;
    }

    @Override // androidx.fragment.app.q
    public int g() {
        return u(false);
    }

    @Override // androidx.fragment.app.q
    public int h() {
        return u(true);
    }

    @Override // androidx.fragment.app.q
    public void i() {
        k();
        this.t.a0(this, false);
    }

    @Override // androidx.fragment.app.q
    public void j() {
        k();
        this.t.a0(this, true);
    }

    @Override // androidx.fragment.app.q
    void l(int i, Fragment fragment, String str, int i2) {
        super.l(i, fragment, str, i2);
        fragment.F = this.t;
    }

    @Override // androidx.fragment.app.q
    public q m(Fragment fragment) {
        FragmentManager fragmentManager = fragment.F;
        if (fragmentManager == null || fragmentManager == this.t) {
            return super.m(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.q
    public q q(Fragment fragment) {
        FragmentManager fragmentManager;
        if (fragment == null || (fragmentManager = fragment.F) == null || fragmentManager == this.t) {
            return super.q(fragment);
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    void s(int i) {
        if (this.i) {
            if (FragmentManager.J0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.c.size();
            for (int i2 = 0; i2 < size; i2++) {
                q.a aVar = (q.a) this.c.get(i2);
                Fragment fragment = aVar.b;
                if (fragment != null) {
                    fragment.E += i;
                    if (FragmentManager.J0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.b + " to " + aVar.b.E);
                    }
                }
            }
        }
    }

    void t() {
        int size = this.c.size() - 1;
        while (size >= 0) {
            q.a aVar = (q.a) this.c.get(size);
            if (aVar.c) {
                if (aVar.a == 8) {
                    aVar.c = false;
                    this.c.remove(size - 1);
                    size--;
                } else {
                    int i = aVar.b.K;
                    aVar.a = 2;
                    aVar.c = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        q.a aVar2 = (q.a) this.c.get(i2);
                        if (aVar2.c && aVar2.b.K == i) {
                            this.c.remove(i2);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(ChatMessage.IS_IMAGE);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.v >= 0) {
            sb.append(" #");
            sb.append(this.v);
        }
        if (this.k != null) {
            sb.append(" ");
            sb.append(this.k);
        }
        sb.append("}");
        return sb.toString();
    }

    int u(boolean z) {
        if (this.u) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.J0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new v("FragmentManager"));
            v("  ", printWriter);
            printWriter.close();
        }
        this.u = true;
        if (this.i) {
            this.v = this.t.k();
        } else {
            this.v = -1;
        }
        this.t.X(this, z);
        return this.v;
    }

    public void v(String str, PrintWriter printWriter) {
        w(str, printWriter, true);
    }

    public void w(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.k);
            printWriter.print(" mIndex=");
            printWriter.print(this.v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.u);
            if (this.h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.h));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.f != 0 || this.g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.g));
            }
            if (this.l != 0 || this.m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.m);
            }
            if (this.n != 0 || this.o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.o);
            }
        }
        if (this.c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            q.a aVar = (q.a) this.c.get(i);
            switch (aVar.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.b);
            if (z) {
                if (aVar.d != 0 || aVar.e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.e));
                }
                if (aVar.f != 0 || aVar.g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.g));
                }
            }
        }
    }

    void x() {
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            q.a aVar = (q.a) this.c.get(i);
            Fragment fragment = aVar.b;
            if (fragment != null) {
                fragment.z = this.w;
                fragment.b2(false);
                fragment.a2(this.h);
                fragment.d2(this.p, this.q);
            }
            switch (aVar.a) {
                case 1:
                    fragment.W1(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.n1(fragment, false);
                    this.t.h(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.a);
                case 3:
                    fragment.W1(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.c1(fragment);
                    break;
                case 4:
                    fragment.W1(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.G0(fragment);
                    break;
                case 5:
                    fragment.W1(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.n1(fragment, false);
                    this.t.r1(fragment);
                    break;
                case 6:
                    fragment.W1(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.v(fragment);
                    break;
                case 7:
                    fragment.W1(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.n1(fragment, false);
                    this.t.m(fragment);
                    break;
                case 8:
                    this.t.p1(fragment);
                    break;
                case 9:
                    this.t.p1(null);
                    break;
                case 10:
                    this.t.o1(fragment, aVar.i);
                    break;
            }
        }
    }

    void y() {
        for (int size = this.c.size() - 1; size >= 0; size--) {
            q.a aVar = (q.a) this.c.get(size);
            Fragment fragment = aVar.b;
            if (fragment != null) {
                fragment.z = this.w;
                fragment.b2(true);
                fragment.a2(FragmentManager.i1(this.h));
                fragment.d2(this.q, this.p);
            }
            switch (aVar.a) {
                case 1:
                    fragment.W1(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.n1(fragment, true);
                    this.t.c1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.a);
                case 3:
                    fragment.W1(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.h(fragment);
                    break;
                case 4:
                    fragment.W1(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.r1(fragment);
                    break;
                case 5:
                    fragment.W1(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.n1(fragment, true);
                    this.t.G0(fragment);
                    break;
                case 6:
                    fragment.W1(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.m(fragment);
                    break;
                case 7:
                    fragment.W1(aVar.d, aVar.e, aVar.f, aVar.g);
                    this.t.n1(fragment, true);
                    this.t.v(fragment);
                    break;
                case 8:
                    this.t.p1(null);
                    break;
                case 9:
                    this.t.p1(fragment);
                    break;
                case 10:
                    this.t.o1(fragment, aVar.h);
                    break;
            }
        }
    }

    Fragment z(ArrayList arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i = 0;
        while (i < this.c.size()) {
            q.a aVar = (q.a) this.c.get(i);
            int i2 = aVar.a;
            if (i2 != 1) {
                if (i2 == 2) {
                    Fragment fragment3 = aVar.b;
                    int i3 = fragment3.K;
                    boolean z = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fragment4 = (Fragment) arrayList.get(size);
                        if (fragment4.K == i3) {
                            if (fragment4 == fragment3) {
                                z = true;
                            } else {
                                if (fragment4 == fragment2) {
                                    this.c.add(i, new q.a(9, fragment4, true));
                                    i++;
                                    fragment2 = null;
                                }
                                q.a aVar2 = new q.a(3, fragment4, true);
                                aVar2.d = aVar.d;
                                aVar2.f = aVar.f;
                                aVar2.e = aVar.e;
                                aVar2.g = aVar.g;
                                this.c.add(i, aVar2);
                                arrayList.remove(fragment4);
                                i++;
                            }
                        }
                    }
                    if (z) {
                        this.c.remove(i);
                        i--;
                    } else {
                        aVar.a = 1;
                        aVar.c = true;
                        arrayList.add(fragment3);
                    }
                } else if (i2 == 3 || i2 == 6) {
                    arrayList.remove(aVar.b);
                    Fragment fragment5 = aVar.b;
                    if (fragment5 == fragment2) {
                        this.c.add(i, new q.a(9, fragment5));
                        i++;
                        fragment2 = null;
                    }
                } else if (i2 != 7) {
                    if (i2 == 8) {
                        this.c.add(i, new q.a(9, fragment2, true));
                        aVar.c = true;
                        i++;
                        fragment2 = aVar.b;
                    }
                }
                i++;
            }
            arrayList.add(aVar.b);
            i++;
        }
        return fragment2;
    }

    a(a aVar) {
        super(aVar.t.t0(), aVar.t.w0() != null ? aVar.t.w0().h().getClassLoader() : null, aVar);
        this.v = -1;
        this.w = false;
        this.t = aVar.t;
        this.u = aVar.u;
        this.v = aVar.v;
        this.w = aVar.w;
    }
}
