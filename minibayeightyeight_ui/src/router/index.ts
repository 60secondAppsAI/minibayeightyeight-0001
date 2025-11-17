import { createRouter, createWebHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Users from '../components/Users.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import Users from '../components/Users.vue';
import UserDetail from '../components/UserDetail.vue';
import Sellers from '../components/Sellers.vue';
import SellerDetail from '../components/SellerDetail.vue';
import Buyers from '../components/Buyers.vue';
import BuyerDetail from '../components/BuyerDetail.vue';
import Items from '../components/Items.vue';
import ItemDetail from '../components/ItemDetail.vue';
import Categorys from '../components/Categorys.vue';
import CategoryDetail from '../components/CategoryDetail.vue';
import Auctions from '../components/Auctions.vue';
import AuctionDetail from '../components/AuctionDetail.vue';
import Bids from '../components/Bids.vue';
import BidDetail from '../components/BidDetail.vue';
import Purchases from '../components/Purchases.vue';
import PurchaseDetail from '../components/PurchaseDetail.vue';
import Reviews from '../components/Reviews.vue';
import ReviewDetail from '../components/ReviewDetail.vue';
import Payments from '../components/Payments.vue';
import PaymentDetail from '../components/PaymentDetail.vue';
import ShoppingCarts from '../components/ShoppingCarts.vue';
import ShoppingCartDetail from '../components/ShoppingCartDetail.vue';
import CartItems from '../components/CartItems.vue';
import CartItemDetail from '../components/CartItemDetail.vue';
import Feedbacks from '../components/Feedbacks.vue';
import FeedbackDetail from '../components/FeedbackDetail.vue';
import WatchLists from '../components/WatchLists.vue';
import WatchListDetail from '../components/WatchListDetail.vue';
import Messages from '../components/Messages.vue';
import MessageDetail from '../components/MessageDetail.vue';
import Notifications from '../components/Notifications.vue';
import NotificationDetail from '../components/NotificationDetail.vue';
import Favorites from '../components/Favorites.vue';
import FavoriteDetail from '../components/FavoriteDetail.vue';
import Accounts from '../components/Accounts.vue';
import AccountDetail from '../components/AccountDetail.vue';
import Reports from '../components/Reports.vue';
import ReportDetail from '../components/ReportDetail.vue';
import Subscriptions from '../components/Subscriptions.vue';
import SubscriptionDetail from '../components/SubscriptionDetail.vue';

const routes = [
  {
    path: '/',
    name: 'home',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: MyDashboard
  },
  
  // Dynamic module routes
  {
    path: '/users',
    name: 'Users',
    component: Users
  },
  {
    path: '/user/:id',
    name: 'UserDetail',
    component: UserDetail,
    props: true
  },
  {
    path: '/sellers',
    name: 'Sellers',
    component: Sellers
  },
  {
    path: '/seller/:id',
    name: 'SellerDetail',
    component: SellerDetail,
    props: true
  },
  {
    path: '/buyers',
    name: 'Buyers',
    component: Buyers
  },
  {
    path: '/buyer/:id',
    name: 'BuyerDetail',
    component: BuyerDetail,
    props: true
  },
  {
    path: '/items',
    name: 'Items',
    component: Items
  },
  {
    path: '/item/:id',
    name: 'ItemDetail',
    component: ItemDetail,
    props: true
  },
  {
    path: '/categorys',
    name: 'Categorys',
    component: Categorys
  },
  {
    path: '/category/:id',
    name: 'CategoryDetail',
    component: CategoryDetail,
    props: true
  },
  {
    path: '/auctions',
    name: 'Auctions',
    component: Auctions
  },
  {
    path: '/auction/:id',
    name: 'AuctionDetail',
    component: AuctionDetail,
    props: true
  },
  {
    path: '/bids',
    name: 'Bids',
    component: Bids
  },
  {
    path: '/bid/:id',
    name: 'BidDetail',
    component: BidDetail,
    props: true
  },
  {
    path: '/purchases',
    name: 'Purchases',
    component: Purchases
  },
  {
    path: '/purchase/:id',
    name: 'PurchaseDetail',
    component: PurchaseDetail,
    props: true
  },
  {
    path: '/reviews',
    name: 'Reviews',
    component: Reviews
  },
  {
    path: '/review/:id',
    name: 'ReviewDetail',
    component: ReviewDetail,
    props: true
  },
  {
    path: '/payments',
    name: 'Payments',
    component: Payments
  },
  {
    path: '/payment/:id',
    name: 'PaymentDetail',
    component: PaymentDetail,
    props: true
  },
  {
    path: '/shoppingCarts',
    name: 'ShoppingCarts',
    component: ShoppingCarts
  },
  {
    path: '/shoppingCart/:id',
    name: 'ShoppingCartDetail',
    component: ShoppingCartDetail,
    props: true
  },
  {
    path: '/cartItems',
    name: 'CartItems',
    component: CartItems
  },
  {
    path: '/cartItem/:id',
    name: 'CartItemDetail',
    component: CartItemDetail,
    props: true
  },
  {
    path: '/feedbacks',
    name: 'Feedbacks',
    component: Feedbacks
  },
  {
    path: '/feedback/:id',
    name: 'FeedbackDetail',
    component: FeedbackDetail,
    props: true
  },
  {
    path: '/watchLists',
    name: 'WatchLists',
    component: WatchLists
  },
  {
    path: '/watchList/:id',
    name: 'WatchListDetail',
    component: WatchListDetail,
    props: true
  },
  {
    path: '/messages',
    name: 'Messages',
    component: Messages
  },
  {
    path: '/message/:id',
    name: 'MessageDetail',
    component: MessageDetail,
    props: true
  },
  {
    path: '/notifications',
    name: 'Notifications',
    component: Notifications
  },
  {
    path: '/notification/:id',
    name: 'NotificationDetail',
    component: NotificationDetail,
    props: true
  },
  {
    path: '/favorites',
    name: 'Favorites',
    component: Favorites
  },
  {
    path: '/favorite/:id',
    name: 'FavoriteDetail',
    component: FavoriteDetail,
    props: true
  },
  {
    path: '/accounts',
    name: 'Accounts',
    component: Accounts
  },
  {
    path: '/account/:id',
    name: 'AccountDetail',
    component: AccountDetail,
    props: true
  },
  {
    path: '/reports',
    name: 'Reports',
    component: Reports
  },
  {
    path: '/report/:id',
    name: 'ReportDetail',
    component: ReportDetail,
    props: true
  },
  {
    path: '/subscriptions',
    name: 'Subscriptions',
    component: Subscriptions
  },
  {
    path: '/subscription/:id',
    name: 'SubscriptionDetail',
    component: SubscriptionDetail,
    props: true
  },

  // Core application routes
  {
    path: '/signin',
    name: 'SignIn',
    component: SignIn
  },
  {
    path: '/users',
    name: 'Users',
    component: Users,
    meta: { requiresAuth: true }
  },
  {
    path: '/settings',
    name: 'Settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
];

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { top: 0 };
  }
});

// Navigation guard for authentication
router.beforeEach((to, from, next) => {
  const auth = useAuth();
  
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    next({ name: 'SignIn', query: { redirect: to.fullPath } });
  } else if (to.name === 'SignIn' && auth.isAuthenticated) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
