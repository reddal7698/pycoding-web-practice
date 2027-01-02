// 할 일과 회원
interface TodoInput {
  title: string;
  dueDate: string | null;
}
interface TodoItem extends TodoInput {
  id: number;
  completed: boolean;
}
interface SignupInput {
  username: string;
  password: string;
  passwordConfirm: string;
}
interface SignedUser {
  username: string;
}

// 게시판과 댓글
interface PostInput {
  title: string;
  content: string;
}
interface PostRow {
  id: number;
  title: string;
  author: string;
  createdAt: string;
}
interface PostDetail extends PostRow {
  content: string;
}
interface CommentRow {
  id: number;
  author: string;
  content: string;
  createdAt: string;
}
interface PostInfo {
  liked: boolean;
  likes: number;
  attached: boolean;
}

// 일정과 가계부
interface ScheduleInput {
  title: string;
  startAt: string;
  endAt: string;
  allDay: boolean;
}
interface ScheduleItem extends ScheduleInput {
  id: number;
}
interface BudgetType {
  code: string;
  kind: string;
  label: string;
}
interface BudgetInput {
  day: string;
  code: string;
  amount: string;
  memo: string;
}
interface BudgetRow extends BudgetInput {
  income: string;
  expense: string;
  balance: string;
}
interface ChartPoint {
  label: string;
  amount: string;
}
interface BudgetReport {
  categories: ChartPoint[];
  months: ChartPoint[];
}

// 설문
interface SurveyRow {
  id: number;
  title: string;
}
interface SurveyDraft {
  title: string;
  questions: {
    prompt: string;
    mode: string;
    options: string[];
  }[];
}
interface AnswerGroup {
  id: number;
  prompt: string;
  mode: string;
  value: number | number[] | null;
  options: { optionId: number; label: string }[];
}
interface ResultGroup {
  questionId: number;
  prompt: string;
  mode: string;
  bars: { label: string; votes: number }[];
}
