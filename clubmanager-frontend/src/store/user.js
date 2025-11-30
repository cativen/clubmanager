import { defineStore } from 'pinia'
import { ref } from 'vue'
import { getToken, setToken, removeToken, getUserInfo, setUserInfo } from '@/utils/auth'

export const useUserStore = defineStore('user', () => {
  // 状态
  const token = ref(getToken())
  const userInfo = ref(getUserInfo())

  // 设置Token
  function setTokenData(newToken) {
    token.value = newToken
    setToken(newToken)
  }

  // 设置用户信息
  function setUserData(info) {
    userInfo.value = info
    setUserInfo(info)
  }

  // 登录
  function login(tokenData, userData) {
    setTokenData(tokenData)
    setUserData(userData)
  }

  // 退出登录
  function logout() {
    token.value = ''
    userInfo.value = null
    removeToken()
  }

  // 检查是否登录
  function isLoggedIn() {
    return !!token.value
  }

  return {
    token,
    userInfo,
    setTokenData,
    setUserData,
    login,
    logout,
    isLoggedIn
  }
})
